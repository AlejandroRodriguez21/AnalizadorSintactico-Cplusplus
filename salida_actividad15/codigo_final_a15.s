	.file	"codigo_final_a15.cpp"
	.text
	.globl	_Z22inicializar_CicloFinalP10CicloFinal
	.def	_Z22inicializar_CicloFinalP10CicloFinal;	.scl	2;	.type	32;	.endef
	.seh_proc	_Z22inicializar_CicloFinalP10CicloFinal
_Z22inicializar_CicloFinalP10CicloFinal:
.LFB2172:
	.seh_endprologue
	ret
	.seh_endproc
	.globl	_Z24M_CicloFinal_principal_1P10CicloFinal
	.def	_Z24M_CicloFinal_principal_1P10CicloFinal;	.scl	2;	.type	32;	.endef
	.seh_proc	_Z24M_CicloFinal_principal_1P10CicloFinal
_Z24M_CicloFinal_principal_1P10CicloFinal:
.LFB2173:
	.seh_endprologue
	movl	$4, %eax
	ret
	.seh_endproc
	.section .rdata,"dr"
.LC0:
	.ascii "RESULTADO DEL EJECUTABLE: \0"
	.text
	.globl	main
	.def	main;	.scl	2;	.type	32;	.endef
	.seh_proc	main
main:
.LFB2174:
	pushq	%rsi
	.seh_pushreg	%rsi
	pushq	%rbx
	.seh_pushreg	%rbx
	subq	$40, %rsp
	.seh_stackalloc	40
	.seh_endprologue
	call	__main
	movl	$26, %r8d
	leaq	.LC0(%rip), %rdx
	movq	.refptr._ZSt4cout(%rip), %rbx
	movq	%rbx, %rcx
	call	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x
	movl	$4, %edx
	movq	%rbx, %rcx
	call	_ZNSo9_M_insertIxEERSoT_
	movq	%rax, %rbx
	movq	(%rax), %rax
	movq	-24(%rax), %rax
	movq	240(%rbx,%rax), %rsi
	testq	%rsi, %rsi
	je	.L7
	cmpb	$0, 56(%rsi)
	je	.L5
	movzbl	67(%rsi), %edx
.L6:
	movsbl	%dl, %edx
	movq	%rbx, %rcx
	call	_ZNSo3putEc
	movq	%rax, %rcx
	call	_ZNSo5flushEv
	movl	$0, %eax
	addq	$40, %rsp
	popq	%rbx
	popq	%rsi
	ret
.L7:
	call	_ZSt16__throw_bad_castv
.L5:
	movq	%rsi, %rcx
	call	_ZNKSt5ctypeIcE13_M_widen_initEv
	movq	(%rsi), %rax
	movl	$10, %edx
	movq	%rsi, %rcx
	call	*48(%rax)
	movl	%eax, %edx
	jmp	.L6
	.seh_endproc
	.def	__main;	.scl	2;	.type	32;	.endef
	.ident	"GCC: (Rev7, Built by MSYS2 project) 16.2.0"
	.def	_ZSt16__ostream_insertIcSt11char_traitsIcEERSt13basic_ostreamIT_T0_ES6_PKS3_x;	.scl	2;	.type	32;	.endef
	.def	_ZNSo9_M_insertIxEERSoT_;	.scl	2;	.type	32;	.endef
	.def	_ZNSo3putEc;	.scl	2;	.type	32;	.endef
	.def	_ZNSo5flushEv;	.scl	2;	.type	32;	.endef
	.def	_ZSt16__throw_bad_castv;	.scl	2;	.type	32;	.endef
	.def	_ZNKSt5ctypeIcE13_M_widen_initEv;	.scl	2;	.type	32;	.endef
	.section	.rdata$.refptr._ZSt4cout, "dr"
	.p2align	3, 0
	.globl	.refptr._ZSt4cout
	.linkonce	discard
.refptr._ZSt4cout:
	.quad	_ZSt4cout
