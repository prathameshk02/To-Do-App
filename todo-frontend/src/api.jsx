const BASE_URL = "http://localhost:9191/tasks";

export const getTasks = async () => {
  const res = await fetch(BASE_URL);
  return res.json();
};

export const addTask = async (task) => {
  const res = await fetch(`${BASE_URL}/add`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(task),
  });
  return res.json();
};

export const toggleTask = async (id) => {
  await fetch(`${BASE_URL}/update/${id}`, {
    method: "PUT",
  });
};

export const deleteTask = async (id) => {
  await fetch(`${BASE_URL}/delete/${id}`, {
    method: "DELETE",
  });
};
