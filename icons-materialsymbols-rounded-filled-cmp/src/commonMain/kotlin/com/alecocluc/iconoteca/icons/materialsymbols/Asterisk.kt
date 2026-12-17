package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 831.37f)
                quadTo(450f, 822.75f, 450f, 810f)
                lineTo(450f, 552f)
                lineTo(268f, 734f)
                quadTo(259.2f, 743f, 247.1f, 743f)
                quadTo(235f, 743f, 226f, 734.16f)
                quadTo(217f, 725.32f, 217f, 713.16f)
                quadTo(217f, 701f, 226f, 692f)
                lineTo(408f, 510f)
                lineTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(409f, 450f)
                lineTo(226f, 267f)
                quadTo(217f, 258.2f, 217f, 246.1f)
                quadTo(217f, 234f, 225.84f, 225f)
                quadTo(234.68f, 216f, 246.84f, 216f)
                quadTo(259f, 216f, 268f, 225f)
                lineTo(450f, 407f)
                lineTo(450f, 150f)
                quadTo(450f, 137.25f, 458.68f, 128.62f)
                quadTo(467.35f, 120f, 480.18f, 120f)
                quadTo(493f, 120f, 501.5f, 128.62f)
                quadTo(510f, 137.25f, 510f, 150f)
                lineTo(510f, 408f)
                lineTo(693f, 225f)
                quadTo(701.8f, 216f, 713.9f, 216f)
                quadTo(726f, 216f, 735f, 224.84f)
                quadTo(744f, 233.68f, 744f, 245.84f)
                quadTo(744f, 258f, 735f, 267f)
                lineTo(552f, 450f)
                lineTo(810f, 450f)
                quadTo(822.75f, 450f, 831.38f, 458.68f)
                quadTo(840f, 467.35f, 840f, 480.18f)
                quadTo(840f, 493f, 831.38f, 501.5f)
                quadTo(822.75f, 510f, 810f, 510f)
                lineTo(553f, 510f)
                lineTo(735f, 692f)
                quadTo(744f, 700.8f, 744f, 712.9f)
                quadTo(744f, 725f, 735.16f, 734f)
                quadTo(726.32f, 743f, 714.16f, 743f)
                quadTo(702f, 743f, 693f, 734f)
                lineTo(510f, 551f)
                lineTo(510f, 810f)
                quadTo(510f, 822.75f, 501.32f, 831.37f)
                quadTo(492.65f, 840f, 479.82f, 840f)
                quadTo(467f, 840f, 458.5f, 831.37f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null
