package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Volcano: ImageVector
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
                quadTo(232f, 539f, 246.55f, 529.5f)
                quadTo(261.1f, 520f, 279f, 520f)
                lineTo(360f, 520f)
                lineTo(425f, 358f)
                quadTo(432f, 341f, 447.08f, 330.5f)
                quadTo(462.15f, 320f, 481f, 320f)
                lineTo(675f, 320f)
                quadTo(695.35f, 320f, 711.17f, 332f)
                quadTo(727f, 344f, 732f, 364f)
                lineTo(858f, 804f)
                quadTo(866f, 833f, 848f, 856.5f)
                quadTo(830f, 880f, 800f, 880f)
                close()
                moveTo(172f, 820f)
                lineTo(800f, 820f)
                lineTo(675f, 380f)
                lineTo(480f, 380f)
                lineTo(408f, 561f)
                quadTo(404.22f, 569.36f, 396.65f, 574.68f)
                quadTo(389.08f, 580f, 380f, 580f)
                lineTo(279f, 580f)
                lineTo(172f, 820f)
                close()
                moveTo(543f, 150f)
                lineTo(543f, 70f)
                quadTo(543f, 57.25f, 551.68f, 48.62f)
                quadTo(560.35f, 40f, 573.18f, 40f)
                quadTo(586f, 40f, 594.5f, 48.62f)
                quadTo(603f, 57.25f, 603f, 70f)
                lineTo(603f, 150f)
                quadTo(603f, 162.75f, 594.32f, 171.37f)
                quadTo(585.65f, 180f, 572.82f, 180f)
                quadTo(560f, 180f, 551.5f, 171.37f)
                quadTo(543f, 162.75f, 543f, 150f)
                close()
                moveTo(703f, 193f)
                lineTo(760f, 136f)
                quadTo(769f, 127f, 781f, 127.5f)
                quadTo(793f, 128f, 802f, 136.2f)
                quadTo(811f, 145.15f, 811f, 157.07f)
                quadTo(811f, 169f, 802f, 178f)
                lineTo(745f, 235f)
                quadTo(736f, 243f, 723.9f, 243.5f)
                quadTo(711.8f, 244f, 703f, 235f)
                quadTo(694f, 226f, 694f, 214f)
                quadTo(694f, 202f, 703f, 193f)
                close()
                moveTo(401f, 235f)
                lineTo(344f, 178f)
                quadTo(335f, 169f, 335.5f, 157f)
                quadTo(336f, 145f, 344.2f, 136f)
                quadTo(353.15f, 127f, 365.07f, 127f)
                quadTo(377f, 127f, 386f, 136f)
                lineTo(443f, 193f)
                quadTo(451f, 202f, 451.5f, 214.1f)
                quadTo(452f, 226.2f, 443f, 235f)
                quadTo(434f, 244f, 422f, 244f)
                quadTo(410f, 244f, 401f, 235f)
                close()
                moveTo(172f, 820f)
                lineTo(800f, 820f)
                lineTo(172f, 820f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
