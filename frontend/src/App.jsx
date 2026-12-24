
import { Routes, Route, Navigate } from 'react-router'

import MainLayout from './layouts/MainLayout'

import DashboardPage from './pages/DashboardPage'
import TicketListPage from './pages/TicketListPage'
import TicketCreatePage from './pages/TicketCreatePage'
import TicketDetailPage from './pages/TicketDetailPage'
import NotFoundPage from './pages/NotFoundPage'

import './App.css'

function App() {

  return (
    <Routes>

      <Route element={<MainLayout />}>

        <Route
          index
          element={<Navigate to="/dashboard" replace />}
        />

        <Route
          path="/dashboard"
          element={<DashboardPage />}
        />

        <Route
          path="/tickets"
          element={<TicketListPage />}
        />

        <Route
          path="/tickets/create"
          element={<TicketCreatePage />}
        />

        <Route
          path="/tickets/:id"
          element={<TicketDetailPage />}
        />

        <Route
          path="*"
          element={<NotFoundPage />}
        />

      </Route>

    </Routes>
  )
}

export default App
