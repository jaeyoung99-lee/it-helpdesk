
import { Outlet } from 'react-router'

import Sidebar from '../components/Sidebar'
import Header from '../components/Header'

function MainLayout() {

  return (
    <div className="main-layout">

      <Sidebar />

      <div className="main-container">

        <Header />

        <main className="main-content">
          <Outlet />
        </main>

      </div>

    </div>
  )
}

export default MainLayout
