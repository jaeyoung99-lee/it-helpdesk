
import { useParams, useNavigate } from 'react-router'

function TicketDetailPage() {

  const { id } = useParams()
  const navigate = useNavigate()

  return (
    <section>

      <div className="page-heading">
        <h1>문의·장애 상세</h1>
        <p>문의 및 장애의 상세 정보를 확인합니다.</p>
      </div>

      <div className="content-card">

        <h2>상세 정보</h2>

        <div className="detail-test">
          전달받은 Ticket ID : <strong>{id}</strong>
        </div>

        <div className="empty-state">
          STEP 13에서 상세 조회 및 수정 화면을 구현합니다.
        </div>

        <button
          type="button"
          className="secondary-button"
          onClick={() => navigate('/tickets')}
        >
          목록으로
        </button>

      </div>

    </section>
  )
}

export default TicketDetailPage
