// ======= SCRIPT PLACEHOLDERS BEGIN =======
const outletId = '/@@outletId@@/';
// ======= SCRIPT PLACEHOLDERS END =======

const sciRouterOutlet = document.querySelector(`sci-router-outlet[name="${outletId}"]`);
console.log(`focusing ${outletId}`);
// fixme: Element does not have a focus method (and I think it would not work anyway, unless sci-router-outlet is focusable)
// move to scion-workbench-client impl, and use sci-viewport as wrapper element?
sciRouterOutlet.focus();
console.log(`focused`);
