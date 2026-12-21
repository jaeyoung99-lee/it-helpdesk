
import { Link } from 'react-router'

function TicketListPage() {

  return (
    <section>

      <div className="page-heading page-heading-row">

        <div>
          <h1>문의·장애 관리</h1>
          <p>등록된 IT 문의 및 장애를 관리합니다.</p>
        </div>

        <Link
          to="/tickets/create"
          className="primary-button"
        >
          신규 등록
        </Link>

      </div>

      <div className="content-card">

        <h2>문의·장애 목록</h2>

        <div className="empty-state">
          STEP 12에서 목록 및 검색 기능을 구현합니다.
        </div>

        <Link
          to="/tickets/1"
          className="secondary-button"
        >
          상세 화면 이동 테스트
        </Link>

      </div>

    </section>
  )
}

export default TicketListPage
