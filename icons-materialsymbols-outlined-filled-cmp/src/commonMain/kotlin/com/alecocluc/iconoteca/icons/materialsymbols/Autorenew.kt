package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Autorenew: ImageVector
    get() {
        if (_Autorenew != null) {
            return _Autorenew!!
        }
        _Autorenew = ImageVector.Builder(
            name = "Autorenew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 629f)
                quadTo(176f, 593f, 168f, 556.5f)
                quadTo(160f, 520f, 160f, 482f)
                quadTo(160f, 351f, 254.5f, 256.5f)
                quadTo(349f, 162f, 480f, 162f)
                lineTo(523f, 162f)
                lineTo(443f, 82f)
                lineTo(482f, 43f)
                lineTo(631f, 192f)
                lineTo(482f, 341f)
                lineTo(442f, 301f)
                lineTo(521f, 222f)
                lineTo(480f, 222f)
                quadTo(373f, 222f, 296.5f, 298.5f)
                quadTo(220f, 375f, 220f, 482f)
                quadTo(220f, 511f, 225.5f, 537f)
                quadTo(231f, 563f, 239f, 586f)
                lineTo(196f, 629f)
                close()
                moveTo(476f, 920f)
                lineTo(327f, 771f)
                lineTo(476f, 622f)
                lineTo(515f, 661f)
                lineTo(435f, 741f)
                lineTo(480f, 741f)
                quadTo(587f, 741f, 663.5f, 664.5f)
                quadTo(740f, 588f, 740f, 481f)
                quadTo(740f, 452f, 735f, 426f)
                quadTo(730f, 400f, 720f, 377f)
                lineTo(763f, 334f)
                quadTo(783f, 370f, 791.5f, 406.5f)
                quadTo(800f, 443f, 800f, 481f)
                quadTo(800f, 612f, 705.5f, 706.5f)
                quadTo(611f, 801f, 480f, 801f)
                lineTo(435f, 801f)
                lineTo(515f, 881f)
                lineTo(476f, 920f)
                close()
            }
        }.build()
        return _Autorenew!!
    }

@Suppress("ObjectPropertyName")
private var _Autorenew: ImageVector? = null
