export async function getQuestions() {
  const res = await fetch("http://localhost:9090/api/keuzehulp/questions")
  return res.json()
}

export async function submitAnswers(payload: any) {
  const res = await fetch("http://localhost:9090/api/keuzehulp/submit", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload)
  })
  return res.json()
}
