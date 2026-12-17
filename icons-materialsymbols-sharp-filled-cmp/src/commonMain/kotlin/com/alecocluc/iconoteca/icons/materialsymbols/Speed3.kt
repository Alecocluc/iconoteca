package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Speed3: ImageVector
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
                quadTo(552f, 621f, 563f, 587.5f)
                quadTo(574f, 554f, 553f, 526f)
                quadTo(492f, 444f, 432f, 362f)
                lineTo(312f, 198f)
                quadTo(336f, 298f, 360f, 395.5f)
                quadTo(384f, 493f, 409f, 593f)
                quadTo(417f, 628f, 451f, 640.5f)
                quadTo(485f, 653f, 519f, 637f)
                close()
                moveTo(151f, 800f)
                quadTo(116f, 737f, 98f, 685.5f)
                quadTo(80f, 634f, 80f, 561f)
                quadTo(80f, 480f, 112.5f, 407f)
                quadTo(145f, 334f, 200.5f, 279.5f)
                quadTo(256f, 225f, 329f, 192.5f)
                quadTo(402f, 160f, 482f, 160f)
                quadTo(565f, 160f, 637.5f, 191.5f)
                quadTo(710f, 223f, 764f, 278f)
                quadTo(818f, 333f, 849f, 405.5f)
                quadTo(880f, 478f, 880f, 561f)
                quadTo(880f, 633f, 860.5f, 686f)
                quadTo(841f, 739f, 808f, 800f)
                lineTo(151f, 800f)
                close()
            }
        }.build()
        return _Speed3!!
    }

@Suppress("ObjectPropertyName")
private var _Speed3: ImageVector? = null
