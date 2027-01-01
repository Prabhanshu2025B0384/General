# UI Design System Forensic Audit
## Secure DMS — Complete Evidence-Based Design System Reference

> **Purpose:** A complete, implementation-level description of the design system used in the Secure DMS application. An AI coding agent given this document should be able to reproduce the same visual language exactly without access to the original source code.

---

## 0. Quick Stack Summary

| Layer | Technology |
|---|---|
| Framework | React 19 + Vite 8 |
| Language | TypeScript 6 |
| Component Library | MUI (Material UI) v9.3.1 |
| Styling Engine | Emotion (via MUI) |
| Theme Approach | MUI `createTheme()` + `ThemeProvider` |
| CSS Utilities | None — no Tailwind, no SCSS, no CSS Modules |
| Icons | `@mui/icons-material` v9.3.1 — Rounded variant only |
| Fonts | Public Sans (primary) via Google Fonts |
| Routing | react-router-dom v7 |

---

## 1. Technology Stack — VERIFIED

| Technology | Package | Exact Version | Purpose | Evidence | Confidence |
|---|---|---|---|---|---|
| React | `react` | 19.2.8 | UI framework | package.json | VERIFIED |
| Vite | `vite` | 8.2.0 | Build tool | package.json | VERIFIED |
| TypeScript | `typescript` | 6.0.2 | Language | package.json | VERIFIED |
| Material UI | `@mui/material` | 9.3.1 | Primary component library | package.json + every .tsx | VERIFIED |
| MUI Icons | `@mui/icons-material` | 9.3.1 | Only icon library | package.json + all imports | VERIFIED |
| Emotion React | `@emotion/react` | 11.14.0 | CSS-in-JS for MUI | package.json | VERIFIED |
| Emotion Styled | `@emotion/styled` | 11.14.1 | CSS-in-JS for MUI | package.json | VERIFIED |
| React Router | `react-router-dom` | 7.18.2 | Routing | package.json | VERIFIED |
| Tailwind CSS | — | — | NOT used | Absent everywhere | VERIFIED |
| shadcn/ui | — | — | NOT used | Absent everywhere | VERIFIED |
| SCSS / CSS Modules | — | — | NOT used | No .scss files | VERIFIED |
| Lucide / React Icons | — | — | NOT used | Absent everywhere | VERIFIED |

### Critical Note
All styling is done exclusively through **MUI's `sx` prop** and **`createTheme()`**. Zero hand-written component CSS exists. The `index.css` and `App.css` files in the project are Vite scaffold defaults with no bearing on the application UI — they are dead code for the DMS app.

---

## 2. Theme Entry Point — VERIFIED

Single source of truth: `src/theme.ts`. Applied globally via `src/main.tsx`:

```tsx
import { ThemeProvider, CssBaseline } from '@mui/material';
import { theme } from './theme';

<ThemeProvider theme={theme}>
  <CssBaseline />
  <App />
</ThemeProvider>
```

---

## 3. Typography System — VERIFIED

### Font Import (index.html)

```html
<link rel="preconnect" href="https://fonts.googleapis.com" />
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
<link
  href="https://fonts.googleapis.com/css2?family=Barlow:wght@400;500;600;700&family=Public+Sans:wght@400;500;600;700;800&display=swap"
  rel="stylesheet" />
```

Note: Barlow is loaded but NOT referenced in theme.ts — it is a dead import.

### Font Stack (theme.ts)

```
"Public Sans", "Inter", "Roboto", "Helvetica", "Arial", sans-serif
```

Primary font: `Public Sans`, weights 400/500/600/700/800

### Font Weights

| Token | Value |
|---|---|
| fontWeightRegular | 400 |
| fontWeightMedium | 500 |
| fontWeightBold | 700 |

### Typography Scale

| Variant | Size | Weight | Line Height | Usage |
|---|---|---|---|---|
| h1 | 4rem (64px) | 800 | 1.25 | Not used in app |
| h2 | 3rem (48px) | 800 | 1.33 | Not used in app |
| h3 | 2rem (32px) | 700 | 1.5 | Not used in app |
| h4 | 1.5rem (24px) | 700 | 1.5 | Page titles |
| h5 | 1.25rem (20px) | 700 | 1.5 | Section headings, stat values |
| h6 | 1.125rem (18px) | 700 | 1.56 | Dialog titles, sidebar app name |
| subtitle1 | 1rem (16px) | 600 | 1.5 | Search result title, notif header |
| subtitle2 | 0.875rem (14px) | 600 | 1.57 | Table doc titles, field labels |
| body1 | 1rem (16px) | 400 | 1.5 | Default body text |
| body2 | 0.875rem (14px) | 400 | 1.57 | Nav items, secondary info |
| button | 0.875rem (14px) | 700 | 1.71 | All button labels |
| caption | 0.75rem (12px) | 400 | MUI default | Timestamps, IDs, sub-labels |

### Key Typography Behaviors

- `textTransform: 'none'` on button variant — buttons do NOT uppercase (overrides MUI default)
- `fontFamily: 'monospace'` applied inline for UUIDs, timestamps, audit data
- Page titles reinforce weight with `sx={{ fontWeight: 700 }}` or `fontWeight: 800`

---

## 4. Color System — VERIFIED

No formal CSS variable token system. All colors defined as JS constants in theme.ts.

### Grey Palette

```ts
const grey = {
  0:   '#FFFFFF',
  100: '#F9FAFB',
  200: '#F4F6F8',
  300: '#DFE3E8',
  400: '#C4CDD5',
  500: '#919EAB',
  600: '#637381',
  700: '#454F5B',
  800: '#212B36',
  900: '#161C24',
};
```

### Primary Palette

```ts
const primary = {
  lighter:      '#C8FAD6',
  light:        '#5BE49B',
  main:         '#00A76F',  // dominant brand color — teal-green
  dark:         '#007867',
  darker:       '#004B50',
  contrastText: '#FFFFFF',
};
```

### Full Color Token Table

| Token / Purpose | Exact Value | Where Defined | Usage |
|---|---|---|---|
| Primary | #00A76F | theme.ts primary.main | Buttons, avatars, active nav, chips |
| Primary lighter | #C8FAD6 | theme.ts | Hover tints |
| Primary light | #5BE49B | theme.ts | — |
| Primary dark | #007867 | theme.ts | Deeper primary states |
| Primary darker | #004B50 | theme.ts | — |
| Background default | #F9FAFB | grey[100] | Page bg, sidebar bg, drawer bg |
| Background paper | #FFFFFF | theme.ts | Cards, dialogs, AppBar, inputs |
| Text primary | #212B36 | grey[800] | Main headings, body text |
| Text secondary | #637381 | grey[600] | Subtext, nav inactive |
| Text disabled | #919EAB | grey[500] | Disabled labels, empty state icons |
| Divider | rgba(145,158,171,0.20) | alpha(grey[500], 0.2) | Table dividers, separators |
| Action hover | rgba(145,158,171,0.08) | alpha(grey[500], 0.08) | Nav hover (inactive) |
| Action selected | rgba(145,158,171,0.16) | alpha(grey[500], 0.16) | Selected state |
| Action disabled | rgba(145,158,171,0.80) | alpha(grey[500], 0.8) | Disabled elements |
| Action disabledBg | rgba(145,158,171,0.24) | alpha(grey[500], 0.24) | Disabled button bg |
| Active nav bg | rgba(0,167,111,0.08) | App.tsx sx | Sidebar active nav item bg |
| Active nav hover | rgba(0,167,111,0.16) | App.tsx sx | Sidebar active nav item hover |
| Notif item bg | rgba(0,167,111,0.04) | App.tsx sx | Unread notification item |
| Notif hover | rgba(0,167,111,0.08) | App.tsx sx | Notification item hover |
| Profile card bg | rgba(145,158,171,0.12) | App.tsx sx | Sidebar user profile card |
| Profile card hover | rgba(145,158,171,0.20) | App.tsx sx | Sidebar user profile card hover |
| Table header bg | rgba(145,158,171,0.12) | theme.ts MuiTableCell | Table th background |
| Table header text | #637381 | theme.ts | Table th text |
| Drawer border color | rgba(145,158,171,0.24) | theme.ts MuiDrawer | Sidebar right border |
| AppBar bg | rgba(255,255,255,0.80) | theme.ts MuiAppBar | Frosted glass topbar |
| Upload drop zone | rgba(0,167,111,0.04) | Documents.tsx sx | Drag-drop zone bg |
| Neutral chip bg | rgba(145,158,171,0.16) | Multiple pages sx | Document type chip |

### MUI Semantic Colors (Chip / Alert)

| Semantic Role | MUI Color | Domain Mapping |
|---|---|---|
| success | success | L5 clearance, active user, READY, chain verified |
| warning | warning | L3 clearance, PROCESSING, download action |
| error | error | L4 clearance, login failed, disabled user, delete |
| info | info | L2 clearance, viewed, assigned officer |
| default | default | L1 clearance, login success |

---

## 5. Spacing System — STRONGLY INFERRED (MUI 8px grid)

MUI default: `spacing(1) = 8px`. All sx prop spacing uses unitless shorthand.

### Translation Table

| MUI Value | Pixels | Usage |
|---|---|---|
| 0.5 | 4px | Chip gap, small margins |
| 1 | 8px | Small gaps, icon padding |
| 1.5 | 12px | Button stack gap, avatar mr |
| 2 | 16px | Card gap, grid gap, list padding |
| 2.5 | 20px | Dialog action padding, form spacing |
| 3 | 24px | Sidebar logo p, nav px, section mb |
| 4 | 32px | Page heading mb, empty state p |
| 5 | 40px | Login p, toolbar px on md |

### Established Patterns

- Page bottom margin before content: `mb: 4` (32px)
- Sidebar logo box: `p: 3` (24px)
- Sidebar nav list: `px: 2` (16px horizontal)
- Card internal padding: `p: 2` to `p: 3`
- Dialog actions: `p: 2` to `p: 2.5`
- Form field gap in dialogs: `gap: 2` to `gap: 2.5`
- Toolbar minHeight: 80px (overrides MUI default 64px)
- Main content padding desktop: `p: 3` sides, `pt: 12` (96px top, clears AppBar)
- Main content padding mobile: `p: 2`, `pt: 10`

---

## 6. Shape / Border System — VERIFIED

### Global Shape
```ts
shape: { borderRadius: 8 }  // 8px base unit
```

### Component Border Radius

| Component | Border Radius | Source |
|---|---|---|
| Button | 8px | theme.ts MuiButton |
| Button large | 8px (height 48px) | theme.ts MuiButton.sizeLarge |
| Card | 16px | theme.ts MuiCard |
| Dialog | 16px | theme.ts MuiDialog |
| ProfileModal | borderRadius:3 = 24px | Inline slotProps |
| OutlinedInput | 8px | theme.ts MuiOutlinedInput |
| Sidebar logo box | borderRadius:1 = 8px | App.tsx sx |
| Sidebar user card | borderRadius:2 = 16px | App.tsx sx |
| Nav item button | borderRadius:2 = 16px | App.tsx sx |
| Avatar | 50% (circle) | MUI default |
| Badge dot | 50% | Inline sx |
| Notification menu | borderRadius:3 = 24px | App.tsx sx |
| Alert | borderRadius:2 = 16px | Login.tsx sx |
| StatCard icon box | borderRadius:2 = 16px | AdminDashboard.tsx sx |
| Upload drop zone | borderRadius:2 = 16px | Documents.tsx sx |
| Profile info cells | borderRadius:2 = 16px | ProfileModal.tsx sx |
| PendingReviews Paper | borderRadius:2 = 16px | PendingReviews.tsx sx |

### Border Styles

| Element | Style | Value |
|---|---|---|
| Sidebar right border | 1px dashed | rgba(145,158,171,0.24) |
| Input default | 1px solid | rgba(145,158,171,0.32) |
| Input focused | 1px solid | #212B36 (not primary green!) |
| Notification menu | 1px solid | rgba(145,158,171,0.16) |
| Notification separator | 1px solid | rgba(145,158,171,0.16) |
| Profile info cell | 1px solid | divider token |
| Upload zone | 2px dashed | primary.main (active) or divider |

---

## 7. Shadow / Elevation System — VERIFIED

Global: `MuiPaper defaultProps elevation: 0`. Shadows applied via explicit boxShadow.

### Shadow Table

| Level | Component | box-shadow |
|---|---|---|
| Elevation 0 | AppBar | none |
| Elevation 1 (card) | Card | 0 0 2px 0 rgba(145,158,171,0.2), 0 12px 24px -4px rgba(145,158,171,0.12) |
| Elevation 2 (modal) | Dialog | 0 0 2px 0 rgba(145,158,171,0.2), 0 24px 48px -12px rgba(145,158,171,0.24) |
| Elevation CTA | Contained Button | 0 8px 16px 0 rgba(0,167,111,0.24) — green glow |
| Elevation CTA hover | Button :hover | 0 8px 16px 0 rgba(0,167,111,0.32) |
| Elevation Search | Search input | 0 8px 16px 0 rgba(145,158,171,0.16) |
| Elevation Flat | PendingReviews Paper | 0 4px 20px rgba(0,0,0,0.05) |

### Named Shadow Tokens (recommended)

```css
--shadow-card:   0 0 2px 0 rgba(145,158,171,0.2), 0 12px 24px -4px rgba(145,158,171,0.12);
--shadow-dialog: 0 0 2px 0 rgba(145,158,171,0.2), 0 24px 48px -12px rgba(145,158,171,0.24);
--shadow-cta:    0 8px 16px 0 rgba(0,167,111,0.24);
--shadow-search: 0 8px 16px 0 rgba(145,158,171,0.16);
--shadow-flat:   0 4px 20px rgba(0,0,0,0.05);
```

---

## 8. Layout Architecture — VERIFIED

### Application Shell

```
<Box display="flex" minHeight="100vh" width="100%">
  <Sidebar />          // 280px drawer
  <AppBar />           // fixed, frosted glass
  <Box component="main" />  // scrollable content
</Box>
```

### Sidebar

| Property | Value |
|---|---|
| Width | 280px (DRAWER_WIDTH constant) |
| Desktop (md+) | variant="permanent" |
| Mobile (xs) | variant="temporary" |
| Background | #F9FAFB |
| Right border | 1px dashed rgba(145,158,171,0.24) |

### AppBar

| Property | Value |
|---|---|
| Position | fixed |
| Background | rgba(255,255,255,0.8) |
| Backdrop filter | blur(6px) — frosted glass |
| Shadow | none |
| Color | #212B36 |
| Toolbar minHeight | 80px |
| Padding horizontal | xs:16px, md:40px |
| Width on desktop | calc(100% - 280px) |

### Main Content

| Property | Value |
|---|---|
| Padding sides | xs:16px, md:24px |
| Padding top | xs:80px, md:96px (clears AppBar) |
| Width | calc(100% - 280px) on desktop |
| Search page max-width | 850px centered |
| PendingReviews max-width | 1200px centered |

### Page Header Pattern (all pages)

```tsx
<Box sx={{ display:'flex', alignItems:'center', justifyContent:'space-between', mb:4 }}>
  <Box>
    <Typography variant="h4" sx={{ fontWeight:700 }}>Page Title</Typography>
    <Breadcrumbs /> {/* or body2 subtitle */}
  </Box>
  <Stack direction="row" spacing={1.5}>
    <Button variant="outlined">Refresh</Button>
    <Button variant="contained">Primary CTA</Button>
  </Stack>
</Box>
```

### Responsive Breakpoints (MUI defaults)

| Breakpoint | Value | Key Usage |
|---|---|---|
| xs | 0px | Mobile base |
| sm | 600px | Login layout switch |
| md | 900px | Permanent drawer shows, AppBar offset |
| lg | 1200px | Login illustration width |
| xl | 1536px | Login illustration max |

---

## 9. Component Patterns — VERIFIED

### 9.1 Card

```tsx
<Card>   // borderRadius:16, shadow from theme, elevation:0
  <TableContainer>
    <Table>
      <TableHead> {/* grey bg + grey text from theme */}
        <TableRow><TableCell>Col</TableCell></TableRow>
      </TableHead>
      <TableBody>
        <TableRow hover><TableCell>...</TableCell></TableRow>
      </TableBody>
    </Table>
  </TableContainer>
</Card>
```

No internal Card padding when wrapping a table.

### 9.2 Chip System

| Chip Usage | Color | Size | Notes |
|---|---|---|---|
| Security clearance | Semantic | small | icon=ShieldRounded `fontSize:'13px !important'`, fontWeight:700 |
| Document type (neutral) | Custom: bgcolor rgba(145,158,171,0.16) | small | No color prop |
| Document status | Semantic | small | fontWeight:700 |
| Topbar clearance | Semantic | small | fontWeight:700, mr:2 |
| Sidebar mini clearance | Semantic | small | fontSize:10, height:20 |
| Notification count | primary | small | height:20, fontSize:11, fontWeight:700 |
| Audit filter active | primary filled | small | variant="filled" |
| Audit filter inactive | default | small | variant="outlined" |

> Icon inside Chip always uses `fontSize: 'XXpx !important'` — the `!important` is required.

### 9.3 Button

| Variant | Color | Usage | Notes |
|---|---|---|---|
| contained | primary | Main CTAs | Green shadow glow |
| contained | error | Delete, Clear | — |
| contained | info | Verify Chain | — |
| outlined | (default) | Secondary (Refresh, Cancel) | — |
| outlined | secondary | Tertiary | — |
| text | inherit | Link-style actions | — |
| size="large" | — | Login submit | height:48 |
| size="small" | — | Table actions, dialog secondary | — |

Padding: `8px 16px`. No text uppercase. Contained shadow: `0 8px 16px 0 rgba(0,167,111,0.24)`.

### 9.4 Dialog / Modal

```tsx
<Dialog open={open} onClose={fn} maxWidth="sm" fullWidth>
  <DialogTitle sx={{ fontWeight:700 }}>Title</DialogTitle>
  <DialogContent dividers>
    {/* content */}
  </DialogContent>
  <DialogActions sx={{ p:2, pt:0 }}>
    <Button color="inherit">Cancel</Button>
    <Button variant="contained">Confirm</Button>
  </DialogActions>
</Dialog>
```

Rules: DialogTitle always fontWeight:700 | dividers on DialogContent | Cancel always color="inherit" | always fullWidth

Max widths: `"xs"` small forms, `"sm"` standard, `"md"` detail views

### 9.5 TextField / Input

- All inputs: `fullWidth` by default
- Dialogs/forms: `size="small"` or default
- Dropdowns: `select` prop with `<MenuItem>` children
- Focused border: `#212B36` (dark grey, NOT primary green)
- Border radius: 8px from theme

Search field pattern (borderless + shadow):
```tsx
sx={{
  '& .MuiOutlinedInput-root': {
    bgcolor: 'background.paper',
    boxShadow: '0 8px 16px 0 rgba(145,158,171,0.16)',
    borderRadius: 2,
    fieldset: { border: 'none' }
  }
}}
```

### 9.6 Avatar Sizes

| Usage | Size | Background | Text |
|---|---|---|---|
| Topbar | 36x36 | primary.main | fontSize:13 fontWeight:700 |
| Sidebar user | 40x40 | primary.main | fontSize:14 fontWeight:700 |
| Profile modal | 64x64 | rgba(255,255,255,0.2) | fontSize:22 fontWeight:700 |
| Table user | 32x32 | primary.main | fontSize:12 |
| Notification | 40x40 | primary.main | icon instead of initials |
| Audit mini | 20x20 | primary.main | fontSize:9 |

Content: 2 uppercase chars from email, e.g. `.slice(0,2).toUpperCase()`

### 9.7 IconButton Pattern

```tsx
<Tooltip title="Action label">
  <IconButton color="primary" onClick={fn}>
    <VisibilityRounded />
  </IconButton>
</Tooltip>
```

Color mapping: primary=view, info=download, secondary=share, warning=retry, error=delete. Always wrapped in Tooltip.

### 9.8 Badge

```tsx
<Badge badgeContent={count} color="error">
  <NotificationsRounded />
</Badge>
```

Used only for notification count in AppBar.

### 9.9 Tabs (AdminDashboard pattern)

```tsx
<Card sx={{ borderRadius:3, overflow:'hidden' }}>
  <Box sx={{ borderBottom:1, borderColor:'divider' }}>
    <Tabs value={tab} onChange={(_, v) => setTab(v)} sx={{ px:2 }}>
      <Tab icon={<Icon />} iconPosition="start" label="Label" />
    </Tabs>
  </Box>
  {loading && <LinearProgress />}
  <TabPanel value={tab} index={0}>
    <Box sx={{ px:3, pb:3 }}>...</Box>
  </TabPanel>
</Card>
```

### 9.10 Stat Card Pattern (AdminDashboard)

```tsx
<Card sx={{ p:2, flex:1, minWidth:100, display:'flex', alignItems:'center', gap:2 }}>
  <Box sx={{
    width:44, height:44, borderRadius:2,
    bgcolor: `${color}22`,   // hex + "22" = ~13% opacity
    display:'flex', alignItems:'center', justifyContent:'center', color
  }}>
    {icon}
  </Box>
  <Box>
    <Typography variant="h5" sx={{ fontWeight:800 }}>{value}</Typography>
    <Typography variant="caption" color="text.secondary">{label}</Typography>
  </Box>
</Card>
```

Stat row: `<Box sx={{ display:'flex', gap:2, mb:3, flexWrap:'wrap' }}>`. Colors used: `#00a76f`, `#2196f3`, `#ff9800`, `#9c27b0`, `#f44336`, `#00bcd4`.

### 9.11 Notification Dropdown

MUI `<Menu>` with:
- Paper: `width:360, mt:1.5, borderRadius:3, border:'1px solid rgba(145,158,171,0.16)', overflow:'hidden'`
- anchorOrigin bottom-right, transformOrigin top-right
- Header: `px:2 py:1.5, borderBottom:'1px solid rgba(145,158,171,0.16)'`
- Body: `maxHeight:400, overflowY:'auto', p:1`
- Each item: MenuItem `borderRadius:2, p:1.5, mb:0.5` + Avatar + content + green dot
- Green dot: `width:8, height:8, borderRadius:'50%', bgcolor:'primary.main'`

### 9.12 Empty State Pattern

```tsx
<TableCell colSpan={N} align="center" sx={{ p:6 }}>
  <Icon sx={{ fontSize:48, color:'text.disabled', mb:1, opacity:0.5 }} />
  <Typography variant="h6" color="text.secondary">No items yet</Typography>
  <Typography variant="body2" color="text.disabled" sx={{ mb:2 }}>Description.</Typography>
  <Button variant="contained" startIcon={<AddIcon />}>CTA</Button>
</TableCell>
```

### 9.13 Loading States

| Context | Component |
|---|---|
| Table loading | `<CircularProgress size={28} />` in full-colspan cell, `p:5` |
| Button loading | `<CircularProgress size={24} color="inherit" />` replaces label |
| Page-level | `<LinearProgress />` at top of Card |
| Inline search | `<CircularProgress size={20} />` in input adornment |

### 9.14 Alert / Error States

```tsx
<Alert severity="error" sx={{ mb:3, borderRadius:2 }}>{msg}</Alert>
<Alert severity="info"  sx={{ mb:3, borderRadius:2 }}>{msg}</Alert>
<Alert severity="success" icon={<CheckCircleRounded />} sx={{ mb:2 }}>{msg}</Alert>
```

### 9.15 Login Page Layout

```tsx
<Box sx={{ display:'flex', minHeight:'100vh', bgcolor:'background.paper' }}>

  {/* Left: illustration — hidden on mobile */}
  <Box sx={{ display:{xs:'none', md:'flex'}, width:{md:480, lg:600, xl:720},
             flexShrink:0, p:5, flexDirection:'column',
             justifyContent:'center', alignItems:'center', position:'relative' }}>
    {/* Logo absolute top-left */}
    <Box sx={{ position:'absolute', top:40, left:40, display:'flex', alignItems:'center' }}>
      <Box sx={{ width:40, height:40, mr:1.5, bgcolor:'primary.main', borderRadius:1,
                 display:'flex', alignItems:'center', justifyContent:'center',
                 color:'white', fontWeight:800, fontSize:20 }}>S</Box>
      <Typography variant="h6" sx={{ fontWeight:700 }}>Secure DMS</Typography>
    </Box>
    <Box component="img" src="...illustration.webp" sx={{ width:'100%', maxWidth:540 }} />
  </Box>

  {/* Right: form panel */}
  <Box sx={{ flexGrow:1, display:'flex', alignItems:'center',
             justifyContent:'center', p:{xs:2, sm:5} }}>
    <Card sx={{ p:{xs:3, sm:5}, width:'100%', maxWidth:480 }}>
      <Typography variant="h4">Sign in to Secure DMS</Typography>
      <Stack spacing={3}>
        <TextField label="Email address" />
        <TextField label="Password" type="password" />
        <Button size="large" variant="contained">Sign In</Button>
      </Stack>
    </Card>
  </Box>

</Box>
```

---

## 10. Icon System — VERIFIED

Library: `@mui/icons-material` v9.3.1. **Exclusively the Rounded variant** — every import ends in `Rounded`.

Icons used (non-exhaustive):
```
FolderRounded, FolderSharedRounded, SearchRounded,
NotificationsRounded, AdminPanelSettingsRounded,
LogoutRounded, ShieldRounded, AccountCircleRounded,
PendingActionsRounded, DescriptionRounded,
AddRounded, DownloadRounded, VisibilityRounded,
CloudUploadRounded, CloseRounded, RefreshRounded,
AutoAwesomeRounded, ShareRounded, CheckCircleRounded,
VerifiedUserRounded, BlockRounded, DeleteRounded,
EditRounded, PersonAddRounded, SecurityRounded,
TimelineRounded, PeopleRounded, BusinessRounded,
BadgeRounded, LockRounded, LoginRounded,
GetAppRounded, UploadFileRounded
```

### Icon Sizing

| Context | Size |
|---|---|
| Default | Inherits from parent |
| Inside Chip | `fontSize: 'Xpx !important'` (12–14px) |
| Page header icon | `fontSize: 32` |
| Empty state icon | `fontSize: 48` |
| Audit log mini | `fontSize: 16` |
| Table action icon | `fontSize="small"` prop |

---

## 11. Sidebar Detailed Spec — VERIFIED

```
[Logo Box]  p:3
  ├── Box 32x32  bgcolor:primary.main  borderRadius:1  text:"S"  fontWeight:800 fontSize:16
  └── Typography h6 fontWeight:700  "Secure DMS"

[User Profile Card]  px:2 pb:2
  └── Box p:2 borderRadius:2 bgcolor:rgba(145,158,171,0.12) cursor:pointer
        hover: bgcolor rgba(145,158,171,0.2) transition:background 0.2s
        ├── Row: Avatar 40x40 + subtitle2 email (truncated 140px) + body2 role + AccountCircle icon disabled
        └── Row: Chip clearance (small, fontSize:10, height:20) + caption "Click to view profile"

[Nav List]  px:2 flexGrow:1
  └── per item: ListItem mb:1
        └── ListItemButton component=Link borderRadius:2
              ACTIVE:          color:primary.main  bgcolor:rgba(0,167,111,0.08)
              ACTIVE hover:    bgcolor:rgba(0,167,111,0.16)
              INACTIVE:        color:text.secondary  bgcolor:transparent
              INACTIVE hover:  bgcolor:rgba(145,158,171,0.08)
              ├── ListItemIcon minWidth:40 color:inherit
              └── ListItemText body2 fontWeight:600(active) | 500(inactive)

[Logout]  p:2
  └── Button fullWidth color="error" startIcon=LogoutRounded
```

Nav items:
```
Documents         /documents          FolderRounded
Shared Documents  /shared-documents   FolderSharedRounded
Search            /search             SearchRounded
Pending Reviews   /pending-reviews    PendingActionsRounded
Admin Panel       /admin              AdminPanelSettingsRounded  (Admin role only)
```

---

## 12. Visual Design Characteristics Summary

1. **Single accent color**: `#00A76F` teal-green. No other brand color.
2. **Grey palette dominates**: neutral surfaces from `#F9FAFB` to `#212B36`.
3. **Frosted glass AppBar**: `rgba(255,255,255,0.8)` + `backdrop-filter: blur(6px)`.
4. **Dashed sidebar border**: `1px dashed rgba(145,158,171,0.24)` — distinctive.
5. **No uppercase buttons**: `textTransform: 'none'` overrides MUI default.
6. **Semantic chip color-coding**: L1–L5 clearance → default/info/warning/error/success.
7. **Public Sans font**: weight 800 for page headings, 700 for section headings.
8. **8px spacing grid**: all spacing follows MUI's 8px unit system.
9. **16px card / dialog radius**: rounded but not pill-shaped.
10. **Elevation-0 paper**: elevation via explicit boxShadow, not MUI elevation layers.
11. **Monospace for IDs**: `fontFamily:'monospace'` inline for UUIDs, timestamps, audit data.
12. **Rounded icons only**: softer, friendlier visual style.
13. **Active nav = tinted bg**: 8% primary opacity, not a solid fill.
14. **Contained buttons glow**: `0 8px 16px 0 rgba(0,167,111,0.24)` green shadow.
15. **Profile header = full primary bg**: section with white text and semi-transparent avatar.

---

## 13. Complete MUI Theme (Reproduction-Ready)

```ts
import { createTheme, alpha } from '@mui/material/styles';

const grey = {
  0:   '#FFFFFF',
  100: '#F9FAFB',
  200: '#F4F6F8',
  300: '#DFE3E8',
  400: '#C4CDD5',
  500: '#919EAB',
  600: '#637381',
  700: '#454F5B',
  800: '#212B36',
  900: '#161C24',
};

const primary = {
  lighter:      '#C8FAD6',
  light:        '#5BE49B',
  main:         '#00A76F',
  dark:         '#007867',
  darker:       '#004B50',
  contrastText: '#FFFFFF',
};

export const theme = createTheme({
  palette: {
    mode: 'light',
    primary,
    grey,
    text: {
      primary:   grey[800],
      secondary: grey[600],
      disabled:  grey[500],
    },
    background: {
      paper:   '#FFFFFF',
      default: grey[100],
    },
    divider: alpha(grey[500], 0.2),
    action: {
      hover:              alpha(grey[500], 0.08),
      selected:           alpha(grey[500], 0.16),
      disabled:           alpha(grey[500], 0.8),
      disabledBackground: alpha(grey[500], 0.24),
      focus:              alpha(grey[500], 0.24),
      hoverOpacity:       0.08,
      disabledOpacity:    0.48,
    },
  },
  typography: {
    fontFamily: '"Public Sans", "Inter", "Roboto", "Helvetica", "Arial", sans-serif',
    fontWeightRegular: 400,
    fontWeightMedium:  500,
    fontWeightBold:    700,
    h1: { fontWeight: 800, lineHeight: 80 / 64,  fontSize: '4rem' },
    h2: { fontWeight: 800, lineHeight: 64 / 48,  fontSize: '3rem' },
    h3: { fontWeight: 700, lineHeight: 1.5,       fontSize: '2rem' },
    h4: { fontWeight: 700, lineHeight: 1.5,       fontSize: '1.5rem' },
    h5: { fontWeight: 700, lineHeight: 1.5,       fontSize: '1.25rem' },
    h6: { fontWeight: 700, lineHeight: 28 / 18,   fontSize: '1.125rem' },
    subtitle1: { fontWeight: 600, lineHeight: 1.5,       fontSize: '1rem' },
    subtitle2: { fontWeight: 600, lineHeight: 22 / 14,   fontSize: '0.875rem' },
    body1:     {                  lineHeight: 1.5,       fontSize: '1rem' },
    body2:     {                  lineHeight: 22 / 14,   fontSize: '0.875rem' },
    button:    { fontWeight: 700, lineHeight: 24 / 14,   fontSize: '0.875rem', textTransform: 'none' },
  },
  shape: { borderRadius: 8 },
  components: {
    MuiCssBaseline: {
      styleOverrides: {
        '*':     { boxSizing: 'border-box' },
        html:    { margin: 0, padding: 0, width: '100%', height: '100%', WebkitOverflowScrolling: 'touch' },
        body:    { margin: 0, padding: 0, width: '100%', height: '100%', backgroundColor: grey[100] },
        '#root': { width: '100%', height: '100%' },
      },
    },
    MuiButton: {
      styleOverrides: {
        root:      { borderRadius: 8, padding: '8px 16px' },
        sizeLarge: { height: 48 },
        contained: {
          boxShadow: `0 8px 16px 0 ${alpha(primary.main, 0.24)}`,
          '&:hover': { boxShadow: `0 8px 16px 0 ${alpha(primary.main, 0.32)}` },
        },
      },
    },
    MuiCard: {
      styleOverrides: {
        root: {
          borderRadius: 16,
          boxShadow: `0 0 2px 0 ${alpha(grey[500], 0.2)}, 0 12px 24px -4px ${alpha(grey[500], 0.12)}`,
          zIndex: 0,
        },
      },
    },
    MuiPaper: {
      defaultProps: { elevation: 0 },
      styleOverrides: { root: { backgroundImage: 'none' } },
    },
    MuiAppBar: {
      styleOverrides: {
        root: {
          backgroundColor: alpha('#FFFFFF', 0.8),
          backdropFilter:  'blur(6px)',
          boxShadow:       'none',
          color:           grey[800],
        },
      },
    },
    MuiDrawer: {
      styleOverrides: {
        paper: {
          borderRight:     `1px dashed ${alpha(grey[500], 0.24)}`,
          backgroundColor: grey[100],
        },
      },
    },
    MuiOutlinedInput: {
      styleOverrides: {
        root: {
          borderRadius: 8,
          '& .MuiOutlinedInput-notchedOutline': {
            borderColor: alpha(grey[500], 0.32),
          },
          '&.Mui-focused .MuiOutlinedInput-notchedOutline': {
            borderWidth: 1,
            borderColor: grey[800],
          },
        },
      },
    },
    MuiDialog: {
      styleOverrides: {
        paper: {
          borderRadius: 16,
          boxShadow: `0 0 2px 0 ${alpha(grey[500], 0.2)}, 0 24px 48px -12px ${alpha(grey[500], 0.24)}`,
        },
      },
    },
    MuiDialogTitle: {
      styleOverrides: { root: { fontWeight: 700 } },
    },
    MuiTableCell: {
      styleOverrides: {
        head: {
          color:           grey[600],
          backgroundColor: alpha(grey[500], 0.12),
          fontWeight:      600,
        },
      },
    },
  },
});
```

### Google Fonts link (add to index.html)

```html
<link rel="preconnect" href="https://fonts.googleapis.com" />
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
<link
  href="https://fonts.googleapis.com/css2?family=Public+Sans:wght@400;500;600;700;800&display=swap"
  rel="stylesheet" />
```

---

## 14. Dark Mode Status

**Light mode only.** `mode: 'light'` in theme. No dark mode toggle, context, or media query in any component. The `index.css` dark mode block is dead Vite scaffold CSS with no effect on the MUI app.

---

## 15. Known Conflicts / Quirks

| Issue | Detail |
|---|---|
| index.css / App.css | Contain Vite scaffold CSS (--accent: #aa3bff etc.) unrelated to MUI app. Overridden by CssBaseline. Ignore them. |
| Barlow font | Loaded in index.html but absent from theme fontFamily. Dead import. |
| ProfileModal radius | Uses borderRadius:3 (24px) vs standard card/dialog 16px. Slightly larger. |
| PendingReviews uses Paper | Uses TableContainer component={Paper} instead of wrapping in Card. Slightly different shadow. |
| Monospace inline | fontFamily:'monospace' applied inline, not via CSS variable or theme token. |
