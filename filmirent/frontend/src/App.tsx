import { Route, Routes } from "react-router-dom"
import './App.css'
import HomePage from "./pages/HomePage"
import Rentals from "./pages/Rentals"
import AddFilm from "./pages/AddFilm"
import ManageFilms from "./pages/ManageFilms"
import Menu from "./components/Menu"

function App() {

  // localhost:5173 on baasURL
  // localhost:5173/ ---> <div>Olen avalehel</div>
  // localhost:5173/rendid ---> <div>Olen rentide lehel</div>
  return (
    <>
      <Menu />

      <Routes>
        <Route path="/" element={ <HomePage /> } />
        <Route path="/rendid" element={ <Rentals /> } />
        <Route path="/lisa-film" element={ <AddFilm /> } />
        <Route path="/halda-filme" element={ <ManageFilms /> } />
        <Route path="/*" element={<div>404 - Not Found</div>} />
      </Routes>
    </>
  )
}

export default App
