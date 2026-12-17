package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Bungalow: ImageVector
    get() {
        if (_Bungalow != null) {
            return _Bungalow!!
        }
        _Bungalow = ImageVector.Builder(
            name = "Bungalow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 840f)
                quadTo(297.25f, 840f, 288.63f, 831.37f)
                quadTo(280f, 822.75f, 280f, 810f)
                lineTo(280f, 554f)
                lineTo(235f, 626f)
                quadTo(228f, 637f, 216.5f, 640f)
                quadTo(205f, 643f, 194.11f, 636.16f)
                quadTo(183.22f, 629.32f, 180.11f, 617.16f)
                quadTo(177f, 605f, 184f, 594f)
                lineTo(455f, 161f)
                quadTo(460f, 154f, 466f, 150.5f)
                quadTo(472f, 147f, 480f, 147f)
                quadTo(488f, 147f, 494f, 150.5f)
                quadTo(500f, 154f, 505f, 161f)
                lineTo(776f, 594f)
                quadTo(783f, 605f, 779.91f, 617.1f)
                quadTo(776.82f, 629.2f, 766f, 636f)
                quadTo(755f, 642f, 743.5f, 639.5f)
                quadTo(732f, 637f, 725f, 626f)
                lineTo(680f, 554f)
                lineTo(680f, 810f)
                quadTo(680f, 822.75f, 671.38f, 831.37f)
                quadTo(662.75f, 840f, 650f, 840f)
                lineTo(310f, 840f)
                close()
                moveTo(340f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 690f)
                quadTo(450f, 677.25f, 458.68f, 668.62f)
                quadTo(467.35f, 660f, 480.18f, 660f)
                quadTo(493f, 660f, 501.5f, 668.62f)
                quadTo(510f, 677.25f, 510f, 690f)
                lineTo(510f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 458f)
                lineTo(480f, 234f)
                lineTo(340f, 458f)
                lineTo(340f, 780f)
                close()
                moveTo(340f, 780f)
                lineTo(620f, 780f)
                lineTo(340f, 780f)
                close()
                moveTo(458.5f, 541.32f)
                quadTo(450f, 532.65f, 450f, 519.82f)
                quadTo(450f, 507f, 458.68f, 498.5f)
                quadTo(467.35f, 490f, 480.18f, 490f)
                quadTo(493f, 490f, 501.5f, 498.68f)
                quadTo(510f, 507.35f, 510f, 520.18f)
                quadTo(510f, 533f, 501.32f, 541.5f)
                quadTo(492.65f, 550f, 479.82f, 550f)
                quadTo(467f, 550f, 458.5f, 541.32f)
                close()
            }
        }.build()
        return _Bungalow!!
    }

@Suppress("ObjectPropertyName")
private var _Bungalow: ImageVector? = null
