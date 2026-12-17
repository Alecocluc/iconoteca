package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Speed3: ImageVector
    get() {
        if (_Speed3 != null) {
            return _Speed3!!
        }
        _Speed3 = ImageVector.Builder(
            name = "Speed3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(519f, 637f)
                quadTo(551f, 622f, 562f, 588.5f)
                quadTo(573f, 555f, 553f, 526f)
                quadTo(505f, 462f, 456f, 396.5f)
                quadTo(407f, 331f, 359f, 265f)
                quadTo(351f, 255f, 340f, 260.5f)
                quadTo(329f, 266f, 332f, 278f)
                lineTo(370f, 436f)
                quadTo(389f, 515f, 409f, 593f)
                quadTo(417f, 628f, 450.5f, 641f)
                quadTo(484f, 654f, 519f, 637f)
                close()
                moveTo(192f, 800f)
                quadTo(174f, 800f, 158.5f, 791.5f)
                quadTo(143f, 783f, 133f, 767f)
                quadTo(107f, 720f, 93.5f, 668f)
                quadTo(80f, 616f, 80f, 561f)
                quadTo(80f, 480f, 112.5f, 407.5f)
                quadTo(145f, 335f, 200.5f, 280f)
                quadTo(256f, 225f, 328.5f, 192.5f)
                quadTo(401f, 160f, 482f, 160f)
                quadTo(565f, 160f, 637.5f, 191.5f)
                quadTo(710f, 223f, 764f, 278f)
                quadTo(818f, 333f, 849f, 405.5f)
                quadTo(880f, 478f, 880f, 561f)
                quadTo(880f, 616f, 866f, 667.5f)
                quadTo(852f, 719f, 826f, 767f)
                quadTo(817f, 783f, 801f, 791.5f)
                quadTo(785f, 800f, 768f, 800f)
                lineTo(192f, 800f)
                close()
            }
        }.build()
        return _Speed3!!
    }

@Suppress("ObjectPropertyName")
private var _Speed3: ImageVector? = null
