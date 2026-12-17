package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VideocamAlert: ImageVector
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
                moveTo(465f, 800f)
                quadTo(488f, 766f, 500f, 728f)
                quadTo(512f, 690f, 512f, 649f)
                quadTo(512f, 537f, 433f, 458f)
                quadTo(354f, 379f, 242f, 379f)
                quadTo(197f, 379f, 156f, 393f)
                quadTo(115f, 407f, 80f, 433f)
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
                lineTo(465f, 800f)
                close()
                moveTo(108f, 783.5f)
                quadTo(52f, 728f, 52f, 650f)
                quadTo(52f, 571f, 108f, 515f)
                quadTo(164f, 459f, 242f, 459f)
                quadTo(320f, 459f, 376f, 515f)
                quadTo(432f, 571f, 432f, 650f)
                quadTo(432f, 728f, 376f, 783.5f)
                quadTo(320f, 839f, 242f, 839f)
                quadTo(164f, 839f, 108f, 783.5f)
                close()
                moveTo(224f, 678f)
                lineTo(259f, 678f)
                lineTo(259f, 535f)
                lineTo(224f, 535f)
                lineTo(224f, 678f)
                close()
                moveTo(242f, 763f)
                quadTo(251f, 763f, 257.5f, 757f)
                quadTo(264f, 751f, 264f, 741f)
                quadTo(264f, 731f, 257.5f, 725f)
                quadTo(251f, 719f, 242f, 719f)
                quadTo(232f, 719f, 226f, 725f)
                quadTo(220f, 731f, 220f, 741f)
                quadTo(220f, 751f, 226f, 757f)
                quadTo(232f, 763f, 242f, 763f)
                close()
            }
        }.build()
        return _VideocamAlert!!
    }

@Suppress("ObjectPropertyName")
private var _VideocamAlert: ImageVector? = null
