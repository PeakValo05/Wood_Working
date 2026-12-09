let currentStep = 1;

function nextStep() {
    if (currentStep === 1) {
        const selected = document.querySelector(
            'input[name="tableStyle"]:checked'
        );
        const error = document.getElementById("table-shape-error");

        if (!selected) {
            if (error) {
                error.classList.remove("d-none");
            }
            return;
        }

        if (error) {
            error.classList.add("d-none");
        }
    }

    if (currentStep < 4) {
        document.getElementById("step" + currentStep).classList.add("d-none");
        currentStep++;
        document.getElementById("step" + currentStep).classList.remove("d-none");

        document.querySelectorAll(".quote-progress__step").forEach((step, index) => {
            const stepNumber = index + 1;
            step.classList.toggle("is-current", stepNumber === currentStep);
            if (stepNumber === currentStep) {
                step.setAttribute("aria-current", "step");
            } else {
                step.removeAttribute("aria-current");
            }
        });
    }
}