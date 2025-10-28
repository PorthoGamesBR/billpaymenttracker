 // Sample bill data
//      const bills = {
//            utilities: [
//                { id: 1, title: "Electricity", dueDate: "2023-11-15", status: "to-pay", proof: null },
//                { id: 2, title: "Water", dueDate: "2023-11-10", status: "paid", proof: "water_receipt.pdf" },
//                { id: 3, title: "Internet", dueDate: "2023-11-20", status: "to-pay", proof: null },
//                { id: 4, title: "Gas", dueDate: "2023-11-05", status: "paid", proof: "gas_receipt.jpg" }
//            ],
//            creditCards: [
//                { id: 5, title: "Visa Card", dueDate: "2023-11-25", status: "to-pay", proof: null },
//                { id: 6, title: "MasterCard", dueDate: "2023-11-18", status: "to-pay", proof: null },
//                { id: 7, title: "Amex", dueDate: "2023-11-12", status: "paid", proof: "amex_receipt.pdf" }
//            ]
//        };

        // DOM elements
        const utilityBillsContainer = document.getElementById('utility-bills-container');
        const creditCardsContainer = document.getElementById('credit-cards-container');
        const paymentModal = document.getElementById('payment-modal');
        const paymentForm = document.getElementById('payment-form');
        const closeBtn = document.querySelector('.close-btn');
        const cancelBtn = document.getElementById('cancel-btn');
        const paymentFileInput = document.getElementById('payment-file');

        // Current bill being processed
        let currentBill = null;


        // Handle status button click
        function handleStatusClick(bill_id, bill_status) {
            if (bill_status === 'À Pagar') {
                // Show modal for uploading proof of payment
                currentBill = bill_id;
                paymentModal.style.display = 'flex';
            } else if (bill_status === 'Paga'){
                let bill_proof = getProofLink(bill_id)
                if (bill_proof) {
                    // In a real app, this would download the actual file
                    window.location.href = bill_proof;
                } else {
                    alert('No proof of payment available for this bill.');
                }
            }
        }

        function getProofLink(bill_id) {
            return `/contas/prova?id=${bill_id}`
        }

        // Render bills
        function renderBills() {
            // Clear containers
            
            const buttons = document.querySelectorAll('.status-btn');
                buttons.forEach(btn => {
                    btn.addEventListener('click', () => handleStatusClick(btn.id,btn.textContent));
                })

        }

        // Handle form submission
        paymentForm.addEventListener('submit', function(e) {
            e.preventDefault();
            
            if (paymentFileInput.files.length > 0) {
                const file = paymentFileInput.files[0];
                const endpoint = "/contas/pay"
                
                // Close modal
                paymentModal.style.display = 'none';
                const formData = new FormData();

                formData.append('file', file);

                // TODO: Change to POST request to contas/pay
                (async () => {
                    try {

                        const res = await fetch(endpoint + "?id=" + currentBill, {
                            method: 'POST',
                            body: formData
                        });

                        if (!res.ok) {
                            const text = await res.text();
                            throw new Error(`Upload failed: ${res.status} ${text}`);
                        }

                        // Optionally handle JSON response
                        // const result = await res.json();
                        window.location.href = '/contas';
                    } catch (err) {
                        console.error(err);
                        alert('Failed to upload proof of payment.');
                    }
                })();
                
                // Reset form
                paymentForm.reset();
            }
        });

        // Close modal events
        closeBtn.addEventListener('click', () => {
            paymentModal.style.display = 'none';
        });
        
        cancelBtn.addEventListener('click', () => {
            paymentModal.style.display = 'none';
        });
        
        // Close modal when clicking outside
        window.addEventListener('click', (e) => {
            if (e.target === paymentModal) {
                paymentModal.style.display = 'none';
            }
        });

        // Initialize the app
        renderBills();