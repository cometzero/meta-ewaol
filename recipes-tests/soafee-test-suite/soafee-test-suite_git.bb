# Copyright (c) 2022-2025, Linaro Limited.
#
# SPDX-License-Identifier: MIT
SUMMARY = "SOAFEE Test Suite"
DESCRIPTION = "Tests used to verify software components interoperability \
and their adherence to the SOAFEE architecture standard."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
SRCREV = "e023ffb0d42c3826f6df4f118250807df03a4e9a"
PV = "0.0.20250128+git${SRCPV}"

SRC_URI = "git://gitlab.com/soafee/soafee-test-suite;protocol=https;branch=main"

S = "${WORKDIR}/git"

inherit allarch

do_patch[noexec] = "1"
do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install () {
    oe_runmake PREFIX=${D}/${prefix} install
}

# VIRTUAL-RUNTIME_container_engine should be set to
# "docker-moby" or "podman" or ""
RDEPENDS:${PN} += "\
    ${VIRTUAL-RUNTIME_container_engine} \
    bats \
    gawk \
    iproute2-ip \
"
