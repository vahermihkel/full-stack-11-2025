import { Link } from "react-router-dom"

function Menu() {
  return (
    <div>
      <Link to="/">
        <button>Avalehele</button>
      </Link>
      <Link to="/rendid">
        <button>Rentide lehele</button>
      </Link>
      <Link to="/lisa-film">
        <button>Lisa film</button>
      </Link>
      <Link to="/halda-filme">
        <button>Halda filme</button>
      </Link>
    </div>
  )
}

export default Menu