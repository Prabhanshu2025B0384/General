import './App.css'
import {useEffect, useState} from "react";
import ProductList from "./assets/ProductList.jsx";
import CategoryFilter from "./assets/CategoryFilter.jsx";

function App() {
  const [products,setProducts]=useState([]);
  useEffect(() => {
    fetch('http://localhost:8080/api/products').then(response=>response.json()).then(data=>setProducts(data));
  }, []);
    const [categories, setCategories] = useState([]);
    useEffect(() => {
        fetch('http://localhost:8080/api/categories').then(response=>response.json()).then(data=>setCategories(data));
    }, []);
    const [selectedCategory, setSelectedCategory] = useState(null);
    const [searchTerm, setSearchTerm] = useState("");
    const [sortOrder, setSortOrder] = useState("asc");


    const handleSearchChange=(event)=>{
        setSearchTerm(event.target.value);
    }
    const handleSortChange=(event)=>{
        setSortOrder(event.target.value);
    }
    const handleCategorySelect=(CategoryId)=>{
        setSelectedCategory(CategoryId?Number(CategoryId):null);
    }

    const filteredproduct = products
        .filter(product => {
            const matchesCategory =
                selectedCategory === null ||
                product.category.id === selectedCategory;

            const matchesSearch =
                product.name.toLowerCase().includes(searchTerm.toLowerCase());

            return matchesCategory && matchesSearch;
        })
        .sort((a, b) => {
            if (sortOrder === "asc") {
                return a.price - b.price;
            } else {
                return b.price - a.price;
            }
        });


  return (
      <div className= 'Container' >
          <h1 className="my-4">Product Catalog</h1>

          <div className="row align-items-center mb-4">

              <div className="col-md-3 col-sm-12 mb-2">
                  <CategoryFilter categories={categories} onSelect={handleCategorySelect}/>
              </div>

              <div className="col-md-5 col-sm-12 mb-2">
                  <input
                      type="text"
                      className="form-control"
                      placeholder="Search for products"
                      onChange={handleSearchChange}
                  />
              </div>
              <div className="col-md-5 col-sm-12 mb-2">
                  <select className="form-control" onChange={handleSortChange}>
                      <option value="asc">Sort By Price:Low to High</option>
                      <option value="des">Sort By Price:High to Low</option>

                  </select>
              </div>


          </div>
        <div>
          {filteredproduct.length?(
              <ProductList products={filteredproduct}/>
          ):(
              <p> No Products Found</p>
          )}
        </div>


      </div>
  )
}

export default App
