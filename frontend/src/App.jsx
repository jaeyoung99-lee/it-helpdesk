
import { useState } from 'react'
import './App.css'

function App() {

  const [count, setCount] = useState(0)

  function handleClick() {
    setCount(count + 1)
  }

  return (
    <div className="app">

      <h1>IT Help Desk</h1>

      <p className="subtitle">
        IT 문의·장애 관리 시스템
      </p>

      <div className="test-card">

        <h2>React 동작 테스트</h2>

        <p>현재 클릭 횟수: {count}</p>

        <button onClick={handleClick}>
          클릭 테스트
        </button>

        <button onClick={() => setCount(0)}>
          초기화
        </button>

      </div>

    </div>
  )
}

export default App