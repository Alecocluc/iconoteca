package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ForkRight: ImageVector
    get() {
        if (_ForkRight != null) {
            return _ForkRight!!
        }
        _ForkRight = ImageVector.Builder(
            name = "ForkRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380.5f, 831.5f)
                quadTo(372f, 823f, 372f, 810f)
                lineTo(372f, 234f)
                lineTo(303f, 303f)
                quadTo(294f, 312f, 282f, 312f)
                quadTo(270f, 312f, 261f, 303f)
                quadTo(252f, 294f, 252f, 282f)
                quadTo(252f, 270f, 261f, 261f)
                lineTo(381f, 141f)
                quadTo(390f, 132f, 402f, 132f)
                quadTo(414f, 132f, 423f, 141f)
                lineTo(543f, 261f)
                quadTo(552f, 270f, 552f, 282f)
                quadTo(552f, 294f, 543f, 303f)
                quadTo(534f, 312f, 522f, 312f)
                quadTo(510f, 312f, 501f, 303f)
                lineTo(432f, 234f)
                lineTo(432f, 554f)
                quadTo(462f, 521f, 503.5f, 500f)
                quadTo(545f, 479f, 607f, 479f)
                quadTo(623f, 479f, 645f, 482f)
                quadTo(667f, 485f, 686f, 490f)
                lineTo(617f, 421f)
                quadTo(608f, 412f, 608f, 400f)
                quadTo(608f, 388f, 617f, 379f)
                quadTo(626f, 370f, 638f, 370f)
                quadTo(650f, 370f, 659f, 379f)
                lineTo(779f, 499f)
                quadTo(788f, 508f, 788f, 520f)
                quadTo(788f, 532f, 779f, 541f)
                lineTo(659f, 661f)
                quadTo(650f, 670f, 638f, 670f)
                quadTo(626f, 670f, 617f, 661f)
                quadTo(608f, 652f, 608f, 640f)
                quadTo(608f, 628f, 617f, 619f)
                lineTo(686f, 550f)
                quadTo(670f, 545f, 648f, 542f)
                quadTo(626f, 539f, 603f, 539f)
                quadTo(546f, 539f, 498.5f, 573f)
                quadTo(451f, 607f, 432f, 670f)
                lineTo(432f, 810f)
                quadTo(432f, 823f, 423.5f, 831.5f)
                quadTo(415f, 840f, 402f, 840f)
                quadTo(389f, 840f, 380.5f, 831.5f)
                close()
            }
        }.build()
        return _ForkRight!!
    }

@Suppress("ObjectPropertyName")
private var _ForkRight: ImageVector? = null
