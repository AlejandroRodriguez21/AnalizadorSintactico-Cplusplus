	.file	"codigo_final_a15.cpp"
	.text
	.globl	_Z30inicializar_PresupuestoPiscinaP18PresupuestoPiscina
	.def	_Z30inicializar_PresupuestoPiscinaP18PresupuestoPiscina;	.scl	2;	.type	32;	.endef
	.seh_proc	_Z30inicializar_PresupuestoPiscinaP18PresupuestoPiscina
_Z30inicializar_PresupuestoPiscinaP18PresupuestoPiscina:
.LFB2172:
	.seh_endprologue
	ret
	.seh_endproc
	.section .rdata,"dr"
.LC0:
	.ascii "Division por cero\0"
.LC1:
	.ascii "Area del fondo (m2): \0"
.LC2:
	.ascii "Area de los muros (m2): \0"
.LC3:
	.ascii "Area total (m2): \0"
.LC4:
	.ascii "Litros necesarios: \0"
.LC5:
	.ascii "Cubetas necesarias: \0"
	.align 8
.LC6:
	.ascii "Cubetas pagadas con promocion: \0"
.LC7:
	.ascii "Costo del material (MXN): \0"
.LC8:
	.ascii "Costo de mano de obra (MXN): \0"
.LC9:
	.ascii "PRESUPUESTO TOTAL (MXN): \0"
	.text
	.globl	_Z42M_PresupuestoPiscina_calcularPresupuesto_1P18PresupuestoPiscinaxxxxxxxxx
	.def	_Z42M_PresupuestoPiscina_calcularPresupuesto_1P18PresupuestoPiscinaxxxxxxxxx;	.scl	2;	.type	32;	.endef
	.seh_proc	_Z42M_PresupuestoPiscina_calcularPresupuesto_1P18PresupuestoPiscinaxxxxxxxxx
_Z42M_PresupuestoPiscina_calcularPresupuesto_1P18PresupuestoPiscinaxxxxxxxxx:
.LFB2173:
	pushq	%r15
	.seh_pushreg	%r15
	pushq	%r14
	.seh_pushreg	%r14
	pushq	%r13
	.seh_pushreg	%r13
	pushq	%r12
	.seh_pushreg	%r12
	pushq	%rbp
	.seh_pushreg	%rbp
	pushq	%rdi
	.seh_pushreg	%rdi
	pushq	%rsi
	.seh_pushreg	%rsi
	pushq	%rbx
	.seh_pushreg	%rbx
	subq	$56, %rsp
	.seh_stackalloc	56
	.seh_endprologue
	movq	160(%rsp), %rcx
	movq	168(%rsp), %r10
	movq	184(%rsp), %r11
	testq	%rcx, %rcx
	je	.L33
	testq	%r10, %r10
	je	.L34
	testq	%r11, %r11
	je	.L35
	movq	%rdx, %r15
	imulq	%r8, %r15
	addq	%r8, %rdx
	imulq	%r9, %rdx
	leaq	(%rdx,%rdx), %rbx
	leaq	(%r15,%rbx), %r12
	leaq	-1(%r12,%rcx), %rax
	cqto
	idivq	%rcx
	movq	%rax, %rdi
	leaq	-1(%r10,%rax), %rax
	cqto
	idivq	%r10
	movq	%rax, 40(%rsp)
	cqto
	idivq	%r11
	imulq	192(%rsp), %rax
	leaq	(%rax,%rdx), %rsi
	movq	%rsi, %r14
	imulq	176(%rsp), %r14
	movq	%r12, %r13
	imulq	200(%rsp), %r13
	leaq	(%r14,%r13), %rax
	movq	%rax, 32(%rsp)
	movq	.refptr._ZSt4cout(%rip), %rbp
	movl	$21, %r8d
	leaq	.LC1(%rip), %rdx
	movq	%rbp, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%r15, %rdx
	movq	%rbp, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	0(%rbp), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbp), %rbp
	testq	%rbp, %rbp
	je	.L36
	cmpb	$0, 56(%rbp)
	je	.L7
	movzbl	67(%rbp), %edx
.L8:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbp
	movq	%rbp, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$24, %r8d
	leaq	.LC2(%rip), %rdx
	movq	%rbp, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rbx, %rdx
	movq	%rbp, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	0(%rbp), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbp), %rbx
	testq	%rbx, %rbx
	je	.L37
	cmpb	$0, 56(%rbx)
	je	.L10
	movzbl	67(%rbx), %edx
.L11:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$17, %r8d
	leaq	.LC3(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%r12, %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L38
	cmpb	$0, 56(%rbx)
	je	.L13
	movzbl	67(%rbx), %edx
.L14:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$19, %r8d
	leaq	.LC4(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rdi, %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L39
	cmpb	$0, 56(%rbx)
	je	.L16
	movzbl	67(%rbx), %edx
.L17:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$20, %r8d
	leaq	.LC5(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	40(%rsp), %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L40
	cmpb	$0, 56(%rbx)
	je	.L19
	movzbl	67(%rbx), %edx
.L20:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$31, %r8d
	leaq	.LC6(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rsi, %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L41
	cmpb	$0, 56(%rbx)
	je	.L22
	movzbl	67(%rbx), %edx
.L23:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$26, %r8d
	leaq	.LC7(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%r14, %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L42
	cmpb	$0, 56(%rbx)
	je	.L25
	movzbl	67(%rbx), %edx
.L26:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$29, %r8d
	leaq	.LC8(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%r13, %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L43
	cmpb	$0, 56(%rbx)
	je	.L28
	movzbl	67(%rbx), %edx
.L29:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$25, %r8d
	leaq	.LC9(%rip), %rdx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	32(%rsp), %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	(%rbx), %rax
	movq	-24(%rax), %rax
	movq	240(%rax,%rbx), %rbx
	testq	%rbx, %rbx
	je	.L44
	cmpb	$0, 56(%rbx)
	je	.L31
	movzbl	67(%rbx), %edx
.L32:
	movsbl	%dl, %edx
	movq	.refptr._ZSt4cout(%rip), %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movq	32(%rsp), %rax
	addq	$56, %rsp
	popq	%rbx
	popq	%rsi
	popq	%rdi
	popq	%rbp
	popq	%r12
	popq	%r13
	popq	%r14
	popq	%r15
	ret
.L33:
	movl	$17, %r8d
	leaq	.LC0(%rip), %rdx
	movq	.refptr._ZSt4cerr(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rbx, %rcx
	call	_ZSt4endlIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_
	movl	$2, %ecx
	call	exit
.L34:
	movl	$17, %r8d
	leaq	.LC0(%rip), %rdx
	movq	.refptr._ZSt4cerr(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rbx, %rcx
	call	_ZSt4endlIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_
	movl	$2, %ecx
	call	exit
.L35:
	movl	$17, %r8d
	leaq	.LC0(%rip), %rdx
	movq	.refptr._ZSt4cerr(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rbx, %rcx
	call	_ZSt4endlIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_
	movl	$2, %ecx
	call	exit
.L36:
	call	_ZSt16__throw_bad_castv
.L7:
	movq	%rbp, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	0(%rbp), %rax
	movl	$10, %edx
	movq	%rbp, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L8
.L37:
	call	_ZSt16__throw_bad_castv
.L10:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L11
.L38:
	call	_ZSt16__throw_bad_castv
.L13:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L14
.L39:
	call	_ZSt16__throw_bad_castv
.L16:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L17
.L40:
	call	_ZSt16__throw_bad_castv
.L19:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L20
.L41:
	call	_ZSt16__throw_bad_castv
.L22:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L23
.L42:
	call	_ZSt16__throw_bad_castv
.L25:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L26
.L43:
	call	_ZSt16__throw_bad_castv
.L28:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L29
.L44:
	call	_ZSt16__throw_bad_castv
.L31:
	movq	%rbx, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rbx), %rax
	movl	$10, %edx
	movq	%rbx, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L32
	.seh_endproc
	.globl	_Z32M_PresupuestoPiscina_principal_1P18PresupuestoPiscina
	.def	_Z32M_PresupuestoPiscina_principal_1P18PresupuestoPiscina;	.scl	2;	.type	32;	.endef
	.seh_proc	_Z32M_PresupuestoPiscina_principal_1P18PresupuestoPiscina
_Z32M_PresupuestoPiscina_principal_1P18PresupuestoPiscina:
.LFB2174:
	subq	$88, %rsp
	.seh_stackalloc	88
	.seh_endprologue
	movq	$100, 72(%rsp)
	movq	$4, 64(%rsp)
	movq	$5, 56(%rsp)
	movq	$4500, 48(%rsp)
	movq	$20, 40(%rsp)
	movq	$2, 32(%rsp)
	movl	$2, %r9d
	movl	$10, %r8d
	movl	$30, %edx
	call	_Z42M_PresupuestoPiscina_calcularPresupuesto_1P18PresupuestoPiscinaxxxxxxxxx
	addq	$88, %rsp
	ret
	.seh_endproc
	.section .rdata,"dr"
.LC10:
	.ascii "RESULTADO DEL EJECUTABLE: \0"
	.text
	.globl	main
	.def	main;	.scl	2;	.type	32;	.endef
	.seh_proc	main
main:
.LFB2175:
	pushq	%rsi
	.seh_pushreg	%rsi
	pushq	%rbx
	.seh_pushreg	%rbx
	subq	$56, %rsp
	.seh_stackalloc	56
	.seh_endprologue
	call	__main
	leaq	47(%rsp), %rcx
	call	_Z32M_PresupuestoPiscina_principal_1P18PresupuestoPiscina
	movq	%rax, %rsi
	movl	$26, %r8d
	leaq	.LC10(%rip), %rdx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movq	%rsi, %rdx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	%rax, %rbx
	movq	(%rax), %rax
	movq	-24(%rax), %rax
	movq	240(%rbx,%rax), %rsi
	testq	%rsi, %rsi
	je	.L50
	cmpb	$0, 56(%rsi)
	je	.L48
	movzbl	67(%rsi), %edx
.L49:
	movsbl	%dl, %edx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$0, %eax
	addq	$56, %rsp
	popq	%rbx
	popq	%rsi
	ret
.L50:
	call	_ZSt16__throw_bad_castv
.L48:
	movq	%rsi, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rsi), %rax
	movl	$10, %edx
	movq	%rsi, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L49
	.seh_endproc
	.def	__main;	.scl	2;	.type	32;	.endef
	.ident	"GCC: (Rev7, Built by MSYS2 project) 16.2.0"
	.def	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x;	.scl	2;	.type	32;	.endef
	.def	_ZNSo9_M_insertIxEERSoT_;	.scl	2;	.type	32;	.endef
	.def	_ZNSo3putEc;	.scl	2;	.type	32;	.endef
	.def	_ZNSo5flushEv;	.scl	2;	.type	32;	.endef
	.def	_ZSt4endlIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_;	.scl	2;	.type	32;	.endef
	.def	exit;	.scl	2;	.type	32;	.endef
	.def	_ZSt16__throw_bad_castv;	.scl	2;	.type	32;	.endef
	.def	_ZNKSt5ctypeIcE13_M_widen_initEv;	.scl	2;	.type	32;	.endef
	.section	.rdata$.refptr._ZSt4cout, "dr"
	.p2align	3, 0
	.globl	.refptr._ZSt4cout
	.linkonce	discard
.refptr._ZSt4cout:
	.quad	_ZSt4cout
	.section	.rdata$.refptr._ZSt4cerr, "dr"
	.p2align	3, 0
	.globl	.refptr._ZSt4cerr
	.linkonce	discard
.refptr._ZSt4cerr:
	.quad	_ZSt4cerr
