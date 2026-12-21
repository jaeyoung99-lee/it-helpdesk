
import { useNavigate } from 'react-router'

function TicketCreatePage() {

  const navigate = useNavigate()

  function handleCancel() {
    navigate('/tickets')
  }

  return (
    <section>

      <div className="page-heading">
        <h1>문의·장애 신규 등록</h1>
        <p>새로운 IT 문의 또는 장애를 등록합니다.</p>
      </div>

      <div className="content-card">

        <h2>기본 정보</h2>

        <div className="empty-state">
          STEP 13에서 신규 등록 Form을 구현합니다.
        </div>

        <div className="button-group">

          <button
            type="button"
            className="secondary-button"
            onClick={handleCancel}
          >
            목록으로
          </button>

        </div>

      </div>

    </section>
  )
}

export default TicketCreatePage
