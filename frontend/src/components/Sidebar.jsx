
import { NavLink, useLocation } from 'react-router'

function Sidebar() {

  const location = useLocation()

  const menus = [
    {
      path: '/dashboard',
      label: '대시보드'
    },
    {
      path: '/tickets',
      label: '문의·장애 관리'
    },
    {
      path: '/tickets/create',
      label: '신규 등록'
    }
  ]

  return (
    <aside className="sidebar">

      <div className="sidebar-brand">
        <h2>IT Help Desk</h2>
        <p>IT Service Management</p>
      </div>

      <nav className="sidebar-menu">

        <div className="menu-section-title">
          WORKSPACE
        </div>

        {menus.map((menu) => (
          <NavLink
            key={menu.path}
            to={menu.path}
            end={
              menu.path !== '/tickets' ||
              location.pathname.replace(/\/+$/, '') === '/tickets/create'
            }
            className={({ isActive }) =>
              isActive
                ? 'menu-item active'
                : 'menu-item'
            }
          >
            {menu.label}
          </NavLink>
        ))}

      </nav>

      <div className="sidebar-footer">
        IT Help Desk v1.0
      </div>

    </aside>
  )
}

export default Sidebar
