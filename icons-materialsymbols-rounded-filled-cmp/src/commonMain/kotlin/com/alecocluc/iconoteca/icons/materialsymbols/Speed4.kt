package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Speed4: ImageVector
    get() {
        if (_Speed4 != null) {
            return _Speed4!!
        }
        _Speed4 = ImageVector.Builder(
            name = "Speed4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(441f, 637f)
                quadTo(476f, 654f, 509.5f, 641f)
                quadTo(543f, 628f, 551f, 593f)
                quadTo(571f, 515f, 590f, 436f)
                lineTo(628f, 278f)
                quadTo(631f, 266f, 620f, 260.5f)
                quadTo(609f, 255f, 601f, 265f)
                quadTo(553f, 331f, 504f, 396.5f)
                quadTo(455f, 462f, 407f, 526f)
                quadTo(387f, 555f, 398f, 588.5f)
                quadTo(409f, 622f, 441f, 637f)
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
        return _Speed4!!
    }

@Suppress("ObjectPropertyName")
private var _Speed4: ImageVector? = null
