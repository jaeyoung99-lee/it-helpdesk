
function DashboardPage() {

  const summary = [
    {
      label: '전체 건수',
      count: 0,
      color: 'total'
    },
    {
      label: '접수',
      count: 0,
      color: 'open'
    },
    {
      label: '처리 중',
      count: 0,
      color: 'progress'
    },
    {
      label: '처리 완료',
      count: 0,
      color: 'resolved'
    }
  ]

  return (
    <section>

      <div className="page-heading">
        <h1>대시보드</h1>
        <p>IT 문의 및 장애 처리 현황을 확인합니다.</p>
      </div>

      <div className="summary-grid">

        {summary.map((item) => (
          <div
            className={`summary-card ${item.color}`}
            key={item.label}
          >
            <span>{item.label}</span>

            <strong>
              {item.count}
              <small> 건</small>
            </strong>
          </div>
        ))}

      </div>

      <div className="content-card">

        <h2>최근 문의·장애</h2>

        <div className="empty-state">
          API 연동 후 최근 등록된 정보가 표시됩니다.
        </div>

      </div>

    </section>
  )
}

export default DashboardPage
