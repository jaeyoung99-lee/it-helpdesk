
import { Link } from 'react-router'

function NotFoundPage() {

  return (
    <div className="not-found">

      <h1>404</h1>

      <h2>페이지를 찾을 수 없습니다.</h2>

      <p>
        요청하신 페이지가 존재하지 않습니다.
      </p>

      <Link
        to="/dashboard"
        className="primary-button"
      >
        대시보드로 이동
      </Link>

    </div>
  )
}

export default NotFoundPage
