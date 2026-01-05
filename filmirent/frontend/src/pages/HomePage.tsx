import { useEffect, useState } from "react"

function HomePage() {
  const [films, setFilms] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/films")
      .then(res => res.json())
      .then(json => setFilms(json))
  }, []);

  return (
    <div>
      {films.map(film => 
        <div>
          <div>{film.id}</div>
          <div>{film.name}</div>
          <div>{film.type}</div>
        </div>
      )}
    </div>
  )
}

export default HomePage