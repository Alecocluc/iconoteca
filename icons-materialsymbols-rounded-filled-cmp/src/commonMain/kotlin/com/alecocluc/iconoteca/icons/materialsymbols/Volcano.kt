package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Volcano: ImageVector
    get() {
        if (_Volcano != null) {
            return _Volcano!!
        }
        _Volcano = ImageVector.Builder(
            name = "Volcano",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 880f)
                lineTo(172f, 880f)
                quadTo(140f, 880f, 121.5f, 853f)
                quadTo(103f, 826f, 117f, 796f)
                lineTo(224f, 556f)
                quadTo(232f, 539f, 246.5f, 529.5f)
                quadTo(261f, 520f, 279f, 520f)
                lineTo(360f, 520f)
                lineTo(425f, 358f)
                quadTo(432f, 341f, 447f, 330.5f)
                quadTo(462f, 320f, 481f, 320f)
                lineTo(675f, 320f)
                quadTo(695f, 320f, 711f, 332f)
                quadTo(727f, 344f, 732f, 364f)
                lineTo(858f, 804f)
                quadTo(866f, 833f, 848f, 856.5f)
                quadTo(830f, 880f, 800f, 880f)
                close()
                moveTo(543f, 150f)
                lineTo(543f, 70f)
                quadTo(543f, 57f, 551.5f, 48.5f)
                quadTo(560f, 40f, 573f, 40f)
                quadTo(586f, 40f, 594.5f, 48.5f)
                quadTo(603f, 57f, 603f, 70f)
                lineTo(603f, 150f)
                quadTo(603f, 163f, 594.5f, 171.5f)
                quadTo(586f, 180f, 573f, 180f)
                quadTo(560f, 180f, 551.5f, 171.5f)
                quadTo(543f, 163f, 543f, 150f)
                close()
                moveTo(703f, 193f)
                lineTo(760f, 136f)
                quadTo(769f, 127f, 781f, 127.5f)
                quadTo(793f, 128f, 802f, 136f)
                quadTo(811f, 145f, 811f, 157f)
                quadTo(811f, 169f, 802f, 178f)
                lineTo(745f, 235f)
                quadTo(736f, 243f, 724f, 243.5f)
                quadTo(712f, 244f, 703f, 235f)
                quadTo(694f, 226f, 694f, 214f)
                quadTo(694f, 202f, 703f, 193f)
                close()
                moveTo(401f, 235f)
                lineTo(344f, 178f)
                quadTo(335f, 169f, 335.5f, 157f)
                quadTo(336f, 145f, 344f, 136f)
                quadTo(353f, 127f, 365f, 127f)
                quadTo(377f, 127f, 386f, 136f)
                lineTo(443f, 193f)
                quadTo(451f, 202f, 451.5f, 214f)
                quadTo(452f, 226f, 443f, 235f)
                quadTo(434f, 244f, 422f, 244f)
                quadTo(410f, 244f, 401f, 235f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
