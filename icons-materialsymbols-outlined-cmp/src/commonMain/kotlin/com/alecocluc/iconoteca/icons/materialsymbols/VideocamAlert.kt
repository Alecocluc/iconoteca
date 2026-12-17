package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VideocamAlert: ImageVector
    get() {
        if (_VideocamAlert != null) {
            return _VideocamAlert!!
        }
        _VideocamAlert = ImageVector.Builder(
            name = "VideocamAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 480f)
                close()
                moveTo(660f, 800f)
                lineTo(465f, 800f)
                quadTo(475.16f, 786.34f, 482.58f, 771.17f)
                quadTo(490f, 756f, 496f, 740f)
                lineTo(660f, 740f)
                lineTo(660f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 399f)
                quadTo(123f, 406f, 108.5f, 414f)
                quadTo(94f, 422f, 80f, 433f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                close()
                moveTo(108f, 783.6f)
                quadTo(52f, 728.2f, 52f, 649.6f)
                quadTo(52f, 571f, 108f, 515f)
                quadTo(164f, 459f, 242f, 459f)
                quadTo(320f, 459f, 376f, 514.87f)
                quadTo(432f, 570.73f, 432f, 650f)
                quadTo(432f, 728.43f, 376f, 783.72f)
                quadTo(320f, 839f, 242f, 839f)
                quadTo(164f, 839f, 108f, 783.6f)
                close()
                moveTo(241.5f, 763f)
                quadTo(251f, 763f, 257.5f, 757f)
                quadTo(264f, 751f, 264f, 741f)
                quadTo(264f, 731f, 257.4f, 725f)
                quadTo(250.8f, 719f, 242f, 719f)
                quadTo(232f, 719f, 226f, 725f)
                quadTo(220f, 731f, 220f, 741f)
                quadTo(220f, 751f, 226f, 757f)
                quadTo(232f, 763f, 241.5f, 763f)
                close()
                moveTo(224f, 678f)
                lineTo(259f, 678f)
                lineTo(259f, 535f)
                lineTo(224f, 535f)
                lineTo(224f, 678f)
                close()
            }
        }.build()
        return _VideocamAlert!!
    }

@Suppress("ObjectPropertyName")
private var _VideocamAlert: ImageVector? = null
