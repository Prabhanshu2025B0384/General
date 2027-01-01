# Production Application UX & Performance Best Practices

## A reusable 28-point checklist for turning a working web application into a proper product

This document is a general engineering checklist for modern data-driven
web applications: React/Vue/Angular frontends, REST/JSON APIs,
relational databases, authentication, and object storage.

The objective is not simply to make APIs faster. The objective is to
make the **entire application feel responsive, predictable, resilient,
and trustworthy**.

The core idea is:

> A production application should avoid unnecessary work, respond
> immediately to user actions, keep useful information visible, fetch
> intelligently, maintain correct state, and clean up everything it
> creates.

------------------------------------------------------------------------

## 1. Server-State Management and Client Caching

### Problem

A common application implementation fetches data every time a page
mounts:

``` text
Open page
  -> request
  -> wait
  -> render

Leave page
  -> return
  -> request again
  -> wait again
```

This makes navigation feel slow even when the backend is perfectly
healthy.

### Best practice

Treat data obtained from the server as **server state**.

Examples:

-   events
-   products
-   registrations
-   posts
-   comments
-   notifications
-   categories
-   dashboard statistics
-   user-specific API data

Use a dedicated server-state solution such as TanStack Query or SWR
rather than scattering fetch calls across components.

A useful model is:

``` text
                 Query Cache
                     |
          +----------+----------+
          |                     |
      Cached data           API request
          |                     |
          v                     v
         UI                  Backend
```

### Desired behavior

First visit:

``` text
Page -> API -> cache -> UI
```

Fresh revisit:

``` text
Page -> cache -> UI immediately
```

Stale revisit:

``` text
Page -> cached UI immediately
     -> background refresh
```

The application should distinguish **no data yet** from **data already
available but being refreshed**.

### Rule

Do not use caching merely to hide bad architecture. First understand
what is being fetched, why, and how often.

------------------------------------------------------------------------

## 2. Targeted Cache Invalidation After Mutations

### Problem

A common mutation flow is:

``` text
Create event
 -> refetch events
 -> refetch categories
 -> refetch featured event
 -> refetch dashboard
 -> refetch registrations
```

This wastes bandwidth and increases latency.

### Best practice

A mutation should update or invalidate only data affected by the
mutation.

For example:

``` text
Create Event
    |
    +-> events
    +-> upcoming events
    +-> featured event, only if relevant
```

Deleting event `123` should remove/invalidate event `123` and the views
that actually contain it.

It should not cause unrelated data to refetch.

### Important

Use the mutation response to update cached data directly when practical.
Otherwise invalidate the smallest useful set of queries.

### Principle

> The scope of cache invalidation should be approximately the scope of
> the data change.

------------------------------------------------------------------------

## 3. Optimistic UI Updates

### Problem

Waiting for a server response before reflecting an obvious action can
make the application feel slow.

For example:

``` text
Click Delete
 -> spinner
 -> network request
 -> response
 -> refetch
 -> item disappears
```

### Better

``` text
Click Delete
 -> item disappears immediately
 -> request executes
 -> success: keep it deleted
 -> failure: restore it and explain the failure
```

This is an optimistic update.

### Good candidates

-   deleting a list item
-   toggling a favorite
-   marking an item read
-   changing a simple status
-   reordering items
-   local preference changes

### Safe implementation

1.  Cancel affected queries.
2.  Snapshot the previous cache.
3.  Update the cache optimistically.
4.  Execute the mutation.
5.  Keep the change if successful.
6.  Roll back if it fails.
7.  Reconcile with the server when appropriate.

### Do not

Use optimistic updates for operations where failure cannot be safely
rolled back.

------------------------------------------------------------------------

## 4. Skeleton Loading and Meaningful Loading States

### Problem

A generic:

``` text
Loading...
```

or a giant centered spinner makes an application feel slower than it
really is.

### Better

Use contextual skeletons that resemble the final content:

``` text
+----------------------+
| ████████████████████ |
| █████████             |
|                       |
| ███████████████       |
| ███████               |
|                       |
| █████████████████     |
+----------------------+
```

Use skeletons for:

-   event cards
-   tables
-   dashboard metrics
-   featured content
-   details pages
-   large lists

### Rules

-   Use skeletons primarily for the first load.
-   Do not replace valid cached content with skeletons during refresh.
-   Keep skeleton dimensions close to the real content to avoid layout
    shifts.
-   Do not animate everything excessively.

A good loading state communicates:

> The application is working.

not:

> The application has stopped.

------------------------------------------------------------------------

## 5. Keep Existing Data Visible During Refetching

This is one of the highest-impact perceived-performance improvements.

### Bad

``` text
Existing results
 -> refresh
 -> blank page
 -> spinner
 -> new results
```

### Better

``` text
Existing results
 -> refresh starts
 -> existing results remain visible
 -> subtle refresh indicator
 -> new results replace old results
```

If a user is reading a registration table, changing a filter should not
unnecessarily erase the table while waiting for the new request.

### Principle

> Background work should not destroy useful foreground information.

This is especially important for:

-   search results
-   admin tables
-   feeds
-   dashboards
-   event lists
-   reports

------------------------------------------------------------------------

## 6. Debounced Search and Filter Inputs

### Problem

Without debouncing:

``` text
R      -> request
Re     -> request
Rea    -> request
Reac   -> request
React  -> request
```

One typing session creates many requests.

### Better

``` text
R
Re
Rea
Reac
React
  |
  +-> wait ~300-400 ms
        |
        +-> one request
```

The exact delay should depend on the product.

### Also implement

-   cancellation of obsolete requests
-   protection against stale responses
-   sensible empty-search behavior
-   minimum query length when useful

### Local vs server search

For a small dataset already loaded into memory:

``` text
fetch once -> filter locally
```

may be ideal.

For large datasets:

``` text
search/filter on server
```

is more scalable.

Do not automatically choose one without considering data size.

------------------------------------------------------------------------

## 7. Cache Empty Results

An empty result is valid data.

For example:

``` json
[]
```

means:

> There are currently no registrations.

It does not mean:

> The previous request failed.

### Bad

``` text
GET registrations -> []
leave page
return -> GET again
leave
return -> GET again
```

### Better

``` text
GET registrations -> []
                 -> cache []
```

Returning to the page can immediately show the empty state, with a
background refresh when the cached result becomes stale.

### Principle

> A valid empty response should be treated as data, not as a reason to
> continuously retry.

------------------------------------------------------------------------

## 8. Use Appropriate Cache Freshness

Caching everything forever is wrong.

Refetching everything on every navigation is also wrong.

Different resources change at different rates.

Example policy:

  Resource               Typical freshness
  ---------------------- -------------------
  Club information       Very long
  Categories             Long
  Public events          Moderate
  Featured event         Moderate
  Upcoming events        Moderate
  Dashboard statistics   Short
  Registrations          Short
  Live status            Very short

These are conceptual categories, not universal TTL values.

### Choose freshness based on

-   how often data changes
-   how harmful stale data is
-   request cost
-   mutation behavior
-   whether background refresh is acceptable

### Important

Cache freshness and cache lifetime are different concepts.

A query can become stale while still being available to display.

------------------------------------------------------------------------

## 9. Complete Data and Resource Lifecycle Management

Every entity should have a complete lifecycle.

For example:

``` text
Event
 |
 +-- database record
 +-- registrations
 +-- image
 +-- attachments
 +-- related metadata
```

Deleting the event should have an explicit policy for each dependent
resource.

### Example

``` text
Delete Event
   |
   +-> dependent registrations
   +-> event database row
   +-> image object
   +-> related resources
```

### Cross-system warning

PostgreSQL and object storage are usually different systems.

A database transaction does not automatically include S3/Storage.

Do not pretend that:

``` text
DB delete + S3 delete
```

is one atomic transaction.

### Safer pattern

1.  Identify dependent resources.
2.  Perform database changes transactionally.
3.  Commit the database transaction.
4.  Perform external cleanup.
5.  Record/retry external cleanup failures.

Every created resource should have an owner and a cleanup path.

------------------------------------------------------------------------

## 10. Clean Up Replaced Files and Resources

Deletion is not the only storage problem.

Suppose an event changes:

``` text
old-image.jpg -> new-image.jpg
```

If the old image remains:

``` text
old-image.jpg  <- orphan
new-image.jpg  <- active
```

Repeated replacements can create large amounts of unused storage.

### Safer sequence

``` text
1. Upload new file.
2. Verify upload succeeded.
3. Update the database reference.
4. Delete the old file.
5. Retry cleanup if deletion fails.
```

Do not delete the old resource before the replacement is safely
available.

This applies to:

-   profile images
-   event images
-   attachments
-   documents
-   thumbnails
-   generated exports
-   videos
-   temporary files

------------------------------------------------------------------------

## 11. Parallelize Independent Requests

### Bad

``` text
await events
await categories
await featured
```

If the three operations do not depend on one another, the total waiting
time can become approximately the sum of all three.

### Better

``` text
events      ----categories  -----+--> results
featured    ----/
```

Run independent requests concurrently.

On the frontend this can be achieved through independent query hooks or
appropriate `Promise.all` usage.

On the backend, independent work can be performed concurrently when it
is actually beneficial and thread/resource usage is understood.

### Do not parallelize dependent operations

For example:

``` text
create user
  -> need user ID
  -> create profile
```

must remain ordered.

------------------------------------------------------------------------

## 12. Backend Caching Where It Actually Helps

Frontend caching is usually the first place to improve navigation.

Backend caching can also help when a server operation is expensive and
data changes infrequently.

Potential candidates:

-   categories
-   configuration
-   public featured content
-   public upcoming content
-   expensive aggregate calculations

### Do not blindly cache

Avoid caching:

-   highly dynamic data
-   security-sensitive state
-   huge datasets
-   data where stale values are dangerous

### A backend cache needs

-   TTL
-   size limits where appropriate
-   invalidation rules
-   monitoring
-   documentation

An in-memory cache is an optimization, not persistent storage.

------------------------------------------------------------------------

## 13. Intelligent Prefetching

Prefetching can eliminate perceived navigation latency.

Example:

``` text
Admin Dashboard
     |
     +-> likely next page: Events
              |
              +-> prefetch small event query
```

When the user clicks Events:

``` text
cached data -> immediate rendering
```

### Good prefetch targets

-   likely next route
-   small payload
-   high-probability navigation
-   cheap request

### Bad prefetch targets

-   every route
-   huge reports
-   expensive queries
-   rarely visited pages

Prefetching should reduce perceived latency without creating unnecessary
traffic.

------------------------------------------------------------------------

## 14. Route and Component Code Splitting

Users should not download the entire application before seeing the
homepage.

For example:

``` text
Public application
    -> public bundle

Admin section
    -> loaded when admin opens it
```

Good candidates for lazy loading:

-   admin modules
-   charts
-   editors
-   large third-party libraries
-   rarely used workflows

### Do not over-split

Creating hundreds of tiny chunks can create overhead.

Split at meaningful application boundaries.

### Goal

Reduce:

-   initial JavaScript
-   parsing
-   execution
-   time to interactive

------------------------------------------------------------------------

## 15. Image and Media Performance

Images often dominate perceived loading time.

### Implement

-   `loading="lazy"` for below-the-fold images
-   `decoding="async"`
-   stable dimensions/aspect ratio
-   `object-fit`
-   fallbacks
-   appropriate image sizes
-   optimized formats when available

### Avoid

-   loading enormous originals for tiny cards
-   layout shifts
-   loading every image immediately
-   broken images with no fallback

### Above the fold

Do not blindly lazy-load the primary hero image if that hurts initial
rendering.

### Storage

Persistent media belongs in durable object storage, not an ephemeral
application filesystem.

------------------------------------------------------------------------

## 16. Progressive Rendering Instead of Whole-Page Waiting

A page may contain:

``` text
Header
Featured event
Events
Categories
Statistics
```

Do not necessarily make all of them wait for the slowest request.

### Better

``` text
Page shell -> immediately

Featured   -> independently
Events     -> independently
Categories -> independently
Stats      -> independently
```

The user sees useful content while slower sections continue loading.

### Goal

The page should become useful as early as possible.

------------------------------------------------------------------------

## 17. Avoid Global Loading Screens for Local Operations

### Bad

Click:

``` text
Save Event
```

and the entire application becomes:

``` text
Loading...
```

### Better

Only the relevant operation enters a pending state.

Examples:

``` text
[Saving...]

[Uploading image...]

[Registering...]

[Deleting...]
```

The rest of the interface remains usable where appropriate.

### Principle

> Loading state should exist at the smallest useful scope.

This also prevents users from feeling that a small operation froze the
entire application.

------------------------------------------------------------------------

## 18. Centralized API Client

Avoid:

``` text
Component A -> custom fetch
Component B -> axios
Component C -> another fetch wrapper
Component D -> manual auth headers
Component E -> different error parser
```

Use a consistent API layer.

Example:

``` text
api/
  client.ts
  auth.ts
  events.ts
  registrations.ts
  admin.ts
```

Centralize:

-   base URL
-   headers
-   authentication
-   JSON parsing
-   common errors
-   timeouts
-   cancellation
-   response normalization

Components should express intent:

``` text
eventsApi.getAll()
eventsApi.create()
eventsApi.update()
eventsApi.delete()
```

rather than implementing HTTP details themselves.

------------------------------------------------------------------------

## 19. Request Cancellation and Race-Condition Prevention

Search, filters, navigation, and rapidly changing inputs can create race
conditions.

Example:

``` text
Request A = search "React"
Request B = search "Java"
```

The user wants Java.

If A returns after B:

``` text
Java results
   |
   +-> React response arrives
   |
   +-> React results overwrite Java
```

### Prevent this with

-   `AbortController`
-   query-library cancellation
-   request IDs
-   stale-response checks

Only the latest relevant request should be allowed to update the current
UI.

Cancellation also reduces unnecessary backend work.

------------------------------------------------------------------------

## 20. Prevent Unnecessary Refetches

Audit every fetching mechanism.

Look for:

-   `useEffect` fetch loops
-   incorrect dependencies
-   component remounts
-   unstable query keys
-   duplicated fetch logic
-   authentication initialization triggering unrelated requests
-   route changes causing unnecessary reloads

### Useful question

For every network request, ask:

> What exact state change caused this request?

If the answer is unclear, the data-fetching architecture needs review.

Every network request should have a reason.

------------------------------------------------------------------------

## 21. URL State for Search, Filters, Sorting, and Pagination

Useful view state often belongs in the URL.

Examples:

``` text
/events?category=technical&search=java
```

``` text
/admin/registrations?event=123&page=2
```

### Benefits

-   refresh preserves the view
-   browser back/forward works
-   filtered pages can be shared
-   debugging becomes easier
-   navigation feels more natural

### Good URL state

-   search
-   filters
-   sort order
-   pagination
-   selected tab

### Never put in URLs

-   passwords
-   tokens
-   secrets
-   sensitive personal information

------------------------------------------------------------------------

## 22. Preserve Useful UI State During Navigation

Users should not feel that the application forgets everything when they
move between pages.

Example:

``` text
Registrations
Search: Rahul
Event: Hackathon
Year: 2
Page: 2
```

User visits Dashboard and comes back.

A good application can restore the useful view.

Possible mechanisms:

-   URL state
-   query cache
-   component state
-   route state
-   session storage when appropriate

Choose the lifetime intentionally.

Do not persist every piece of temporary UI state forever.

------------------------------------------------------------------------

## 23. Structured Error Handling and Recovery

Avoid:

``` text
Something went wrong.
```

for every error.

Different errors require different recovery actions.

  Situation         Recommended UX
  ----------------- ------------------------------------------
  400               Explain invalid input
  401               Authenticate again
  403               Explain lack of permission
  404               Explain missing resource
  409               Explain conflict
  429               Explain rate limiting
  5xx               Explain server problem
  Network failure   Explain connectivity problem
  Timeout           Explain that the operation took too long

### Background refresh failure

If valid cached data exists:

``` text
Keep data visible
+
show small refresh error
+
Retry
```

Do not destroy useful information because a background request failed.

### Good

> Couldn't refresh registrations. Your previous results are still shown.
> Retry.

### Bad

> Error 500.

------------------------------------------------------------------------

## 24. Sensible Timeouts and Slow-Backend UX

Requests should not hang forever.

But a timeout must account for real infrastructure.

Production can have:

-   cold starts
-   database connection setup
-   network latency
-   temporary provider delays

### Implement

-   reasonable request timeout
-   cancellation
-   retries only when safe
-   useful slow-request messaging

For example:

``` text
Loading...
```

then, if appropriate:

``` text
This is taking longer than usual.
```

then:

``` text
The server may be starting up. Please wait or retry.
```

### Avoid retry storms

Aggressive automatic retries can make a struggling backend worse.

Use exponential backoff and retry only operations that are safe to
retry.

------------------------------------------------------------------------

## 25. Design for Cold Starts and Variable Network Conditions

Local development is not production.

Local:

``` text
Browser -> localhost
```

Production:

``` text
Browser
  -> CDN/hosting
  -> API server
  -> database
  -> storage
```

There can be significantly more latency.

Free or serverless hosting can also introduce cold starts.

### Design for

-   first request being slower
-   subsequent requests being faster
-   mobile networks
-   high latency
-   temporary network failures
-   intermittent connectivity

Do not attempt to hide every delay.

Give the user useful feedback.

Do not build fake keepalive traffic solely to defeat a hosting
provider's free-tier behavior unless the provider explicitly supports
and permits such a design.

------------------------------------------------------------------------

## 26. Measure Performance Before and After Optimization

Do not optimize entirely from intuition.

Measure representative user flows.

### Frontend

Measure:

-   initial page load
-   time to useful UI
-   time to interactive
-   JavaScript bundle size
-   number of requests
-   duplicate requests
-   image transfer size

### Backend

Measure:

-   endpoint latency
-   database query latency
-   number of queries
-   response size
-   error rate
-   slow requests

### User flows

Measure:

``` text
Homepage first visit
Homepage revisit

Events first visit
Events revisit

Registrations first visit
Registrations revisit

Dashboard first visit
Dashboard revisit

Search
Create
Update
Delete
Register
```

### Example

Before:

``` text
Registrations first visit: 900 ms
Registrations revisit: 900 ms
```

After:

``` text
Registrations first visit: 900 ms
Registrations revisit: cached / near immediate
```

The backend did not magically become faster.

The application simply stopped waiting when it did not need to.

------------------------------------------------------------------------

## 27. Efficient Backend APIs, Database Queries, and Pagination

Frontend optimization cannot compensate for an inefficient backend.

### Audit for

-   N+1 queries
-   duplicate queries
-   unnecessary entity loading
-   huge response payloads
-   inefficient filters
-   missing indexes
-   unnecessary joins
-   repeated aggregate calculations
-   unbounded list endpoints

### Pagination

Growing resources should not return unlimited rows.

Instead of:

``` text
GET /registrations
```

eventually returning tens of thousands of records:

``` text
GET /registrations?page=0&size=25
```

Use pagination for:

-   registrations
-   users
-   orders
-   messages
-   reports
-   events when the dataset grows

### Return only what the screen needs

A registration table may need:

``` text
id
name
email
college
year
event
createdAt
```

It may not need a giant entity graph.

### Database indexes

Add indexes based on actual query patterns.

Good candidates are often:

-   foreign keys
-   frequently filtered fields
-   frequently sorted fields
-   common lookup fields

Do not index every column.

------------------------------------------------------------------------

## 28. Consistent Product-Level UX and Resilience

The previous points are individual techniques. This point is about
applying them consistently.

For every major user action, the product should answer four questions.

### 1. What is happening?

Use:

-   skeleton
-   localized spinner
-   progress indicator
-   pending button

### 2. Did it work?

Use:

-   immediate UI update
-   success message
-   toast
-   confirmation

### 3. If it failed, what can I do?

Use:

-   meaningful error
-   retry
-   rollback
-   preserved form input

### 4. What happens if I leave and come back?

Use:

-   cache
-   preserved filters
-   preserved navigation state

### Desirable interaction model

``` text
USER ACTION
    |
    v
IMMEDIATE UI FEEDBACK
    |
    v
LOCAL/CACHED STATE
    |
    v
SERVER OPERATION
    |
    +------ success ------+
    |                     |
    v                     v
TARGETED CACHE UPDATE   FAILURE
                          |
                          v
                     ROLLBACK/RETRY
                          |
                          v
                    CLEAR EXPLANATION
```

### Final resource lifecycle

For every resource:

``` text
CREATE
  |
  v
OWN
  |
  v
READ
  |
  v
UPDATE
  |
  v
REPLACE
  |
  v
DELETE
  |
  v
CLEAN UP DEPENDENCIES
```

If an application cannot explain what happens to its database records,
cached data, uploaded files, and dependent records when an entity is
deleted or replaced, its lifecycle design is incomplete.

------------------------------------------------------------------------

# Universal Production Checklist

Before calling a data-driven application production-ready, verify:

-   [ ] Server-state caching exists.
-   [ ] Cache freshness is intentional.
-   [ ] Mutations use targeted invalidation.
-   [ ] Optimistic updates are used where appropriate.
-   [ ] Loading states are localized.
-   [ ] Important first loads have skeletons.
-   [ ] Existing data remains visible during background refresh.
-   [ ] Search is debounced.
-   [ ] Obsolete requests can be cancelled.
-   [ ] Race conditions are handled.
-   [ ] Independent requests run concurrently.
-   [ ] Large routes are code-split.
-   [ ] Images are handled efficiently.
-   [ ] API communication is centralized.
-   [ ] Useful filters can survive navigation.
-   [ ] Growing lists are paginated.
-   [ ] Database queries have been reviewed.
-   [ ] Appropriate database indexes exist.
-   [ ] Backend caching is used selectively.
-   [ ] Cold starts and slow networks have acceptable UX.
-   [ ] Timeouts are sensible.
-   [ ] Errors are actionable.
-   [ ] Delete operations clean dependent data.
-   [ ] Replaced files are cleaned up.
-   [ ] Cache is reconciled after mutations.
-   [ ] Private cached data is cleared appropriately on logout/session
    change.
-   [ ] Performance is measured before and after major optimization.

------------------------------------------------------------------------

# Priority Order for Real Projects

You do not need to implement everything at once.

## Tier 1 --- Highest impact

1.  Server-state caching
2.  Targeted invalidation
3.  Remove unnecessary refetches
4.  Localized loading
5.  Skeletons
6.  Keep cached data visible during refresh
7.  Debounced search
8.  Request cancellation
9.  Parallel independent requests
10. Complete data/resource lifecycle

## Tier 2 --- Strong production improvements

11. Optimistic updates
12. URL state
13. Navigation-state preservation
14. Central API client
15. Pagination
16. Database query optimization
17. Appropriate indexes
18. Image optimization
19. Code splitting
20. Structured error recovery

## Tier 3 --- Advanced optimization

21. Intelligent prefetching
22. Backend caching
23. Efficient aggregate endpoints
24. Fine-grained cache policies
25. Performance instrumentation
26. Advanced media optimization
27. Background cleanup/retry mechanisms
28. Detailed performance budgets

------------------------------------------------------------------------

# Anti-Patterns to Avoid

## Fetch on every mount

``` text
mount -> fetch
mount -> fetch
mount -> fetch
```

Use server-state caching.

## Full-page spinner for every operation

Use localized loading.

## Refetch everything after every mutation

Use targeted invalidation.

## Cache everything forever

Use freshness policies.

## Optimistic updates without rollback

Always define failure behavior.

## Search request on every keystroke

Debounce and cancel obsolete requests.

## Delete a database row but leave its files

Define complete resource lifecycle.

## Replace a file but keep the old one forever

Clean obsolete resources.

## Return entire database tables

Paginate and return only necessary fields.

## Sequentially request independent data

Run independent work concurrently.

## Hide all content during refresh

Keep useful information visible.

## Treat empty results as errors

An empty result can be correct data.

## Put server state in arbitrary component state

Use a consistent server-state strategy.

## Duplicate API logic everywhere

Centralize communication.

## Ignore mobile and slow-network behavior

Test realistic conditions.

------------------------------------------------------------------------

# Core Philosophy

A fast application is not necessarily one where every API request takes
20 milliseconds.

A fast-feeling application is one where the user rarely has to **wait
unnecessarily**.

The important distinction is:

``` text
ACTUAL LATENCY
      vs.
PERCEIVED LATENCY
```

Suppose an API request takes 800 ms.

### Poor UX

``` text
blank page
   |
800 ms spinner
   |
content
```

### Better UX

``` text
cached content
   |
background refresh
   |
updated content
```

The network still took 800 ms.

The user simply did not experience 800 ms of dead time.

------------------------------------------------------------------------

# The Three Questions Every Engineering Team Should Ask

Before shipping a feature, ask:

## 1. What happens when the data is already cached?

The user should not unnecessarily wait.

## 2. What happens when the operation fails?

The application should recover without corrupting state or destroying
useful UI.

## 3. What happens when the resource is deleted or replaced?

Every database record, cache entry, file, dependent record, and external
resource needs an explicit lifecycle.

------------------------------------------------------------------------

# Final Principle

> **A production application should do fewer unnecessary things, respond
> immediately, cache intelligently, fetch only what it needs, keep
> useful information visible, handle failures gracefully, clean up
> everything it creates, and measure performance instead of guessing.**

The desired application loop is:

``` text
USER ACTION
    |
    v
IMMEDIATE FEEDBACK
    |
    v
LOCAL/CACHED STATE
    |
    v
SERVER OPERATION
    |
    v
TARGETED UPDATE
    |
    v
RECONCILIATION
    |
    v
CONSISTENT UI
```

And the desired data lifecycle is:

``` text
CREATE
  -> OWN
  -> READ
  -> UPDATE
  -> REPLACE
  -> DELETE
  -> CLEAN UP
```

And the desired optimization loop is:

``` text
MEASURE
  -> IDENTIFY BOTTLENECK
  -> REMOVE UNNECESSARY WORK
  -> CACHE APPROPRIATELY
  -> PARALLELIZE INDEPENDENT WORK
  -> IMPROVE PERCEIVED PERFORMANCE
  -> MEASURE AGAIN
```

The objective is not to make every request magically instant.

The objective is to make the application **feel immediate while
remaining correct**.
