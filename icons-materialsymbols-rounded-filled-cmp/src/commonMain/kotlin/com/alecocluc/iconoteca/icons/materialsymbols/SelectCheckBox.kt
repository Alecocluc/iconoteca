package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SelectCheckBox: ImageVector
    get() {
        if (_SelectCheckBox != null) {
            return _SelectCheckBox!!
        }
        _SelectCheckBox = ImageVector.Builder(
            name = "SelectCheckBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(751f, 120f)
                quadTo(763.75f, 120f, 772.38f, 128.68f)
                quadTo(781f, 137.35f, 781f, 150.18f)
                quadTo(781f, 163f, 772.38f, 171.5f)
                quadTo(763.75f, 180f, 751f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 443f)
                quadTo(780f, 430.25f, 788.68f, 421.62f)
                quadTo(797.35f, 413f, 810.18f, 413f)
                quadTo(823f, 413f, 831.5f, 421.62f)
                quadTo(840f, 430.25f, 840f, 443f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(461f, 588f)
                lineTo(822f, 227f)
                quadTo(831f, 218f, 843f, 218f)
                quadTo(855f, 218f, 864f, 227f)
                quadTo(873f, 236f, 873f, 248.2f)
                quadTo(873f, 260.39f, 864f, 269f)
                lineTo(482f, 651f)
                quadTo(473f, 660f, 461f, 660f)
                quadTo(449f, 660f, 440f, 651f)
                lineTo(260f, 471f)
                quadTo(251f, 462f, 251f, 450f)
                quadTo(251f, 438f, 260f, 429f)
                quadTo(269f, 420f, 281f, 420f)
                quadTo(293f, 420f, 302f, 429f)
                lineTo(461f, 588f)
                close()
            }
        }.build()
        return _SelectCheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _SelectCheckBox: ImageVector? = null
