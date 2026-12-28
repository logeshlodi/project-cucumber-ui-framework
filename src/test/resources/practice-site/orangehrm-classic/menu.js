// The main menu shared by the classic pages, as in OrangeHRM 4: Dashboard, Directory and Time.
document.body.insertAdjacentHTML('afterbegin', `
  <nav id="mainMenu" aria-label="Main menu">
    <a href="dashboard.html">Dashboard</a> |
    <a href="directory.html">Directory</a> |
    <a href="timesheet.html">Time</a>
  </nav>`);
