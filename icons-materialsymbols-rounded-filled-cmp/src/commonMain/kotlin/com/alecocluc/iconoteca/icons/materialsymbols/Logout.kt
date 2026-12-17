package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Logout: ImageVector
    get() {
        if (_Logout != null) {
            return _Logout!!
        }
        _Logout = ImageVector.Builder(
            name = "Logout",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(449f, 120f)
                quadTo(461.75f, 120f, 470.38f, 128.68f)
                quadTo(479f, 137.35f, 479f, 150.18f)
                quadTo(479f, 163f, 470.38f, 171.5f)
                quadTo(461.75f, 180f, 449f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(449f, 780f)
                quadTo(461.75f, 780f, 470.38f, 788.68f)
                quadTo(479f, 797.35f, 479f, 810.18f)
                quadTo(479f, 823f, 470.38f, 831.5f)
                quadTo(461.75f, 840f, 449f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(725f, 510f)
                lineTo(390f, 510f)
                quadTo(377.25f, 510f, 368.63f, 501.32f)
                quadTo(360f, 492.65f, 360f, 479.82f)
                quadTo(360f, 467f, 368.63f, 458.5f)
                quadTo(377.25f, 450f, 390f, 450f)
                lineTo(723f, 450f)
                lineTo(642f, 369f)
                quadTo(633f, 360f, 633.5f, 348f)
                quadTo(634f, 336f, 643f, 327f)
                quadTo(652f, 318f, 664.5f, 318f)
                quadTo(677f, 318f, 686f, 327f)
                lineTo(819f, 460f)
                quadTo(828f, 469f, 828f, 481f)
                quadTo(828f, 493f, 819f, 502f)
                lineTo(687f, 634f)
                quadTo(678.2f, 643f, 666.1f, 642.5f)
                quadTo(654f, 642f, 644.61f, 633f)
                quadTo(636f, 624f, 636f, 611.5f)
                quadTo(636f, 599f, 645f, 590f)
                lineTo(725f, 510f)
                close()
            }
        }.build()
        return _Logout!!
    }

@Suppress("ObjectPropertyName")
private var _Logout: ImageVector? = null
