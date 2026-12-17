package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speaker: ImageVector
    get() {
        if (_Speaker != null) {
            return _Speaker!!
        }
        _Speaker = ImageVector.Builder(
            name = "Speaker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 880f)
                lineTo(260f, 880f)
                quadTo(235f, 880f, 217.5f, 862.5f)
                quadTo(200f, 845f, 200f, 820f)
                lineTo(200f, 140f)
                quadTo(200f, 115f, 217.5f, 97.5f)
                quadTo(235f, 80f, 260f, 80f)
                lineTo(700f, 80f)
                quadTo(725f, 80f, 742.5f, 97.5f)
                quadTo(760f, 115f, 760f, 140f)
                lineTo(760f, 820f)
                quadTo(760f, 845f, 742.5f, 862.5f)
                quadTo(725f, 880f, 700f, 880f)
                close()
                moveTo(535f, 334f)
                quadTo(557f, 312f, 557f, 280f)
                quadTo(557f, 248f, 535f, 226f)
                quadTo(513f, 204f, 481f, 204f)
                quadTo(449f, 204f, 427f, 226f)
                quadTo(405f, 248f, 405f, 280f)
                quadTo(405f, 312f, 427f, 334f)
                quadTo(449f, 356f, 481f, 356f)
                quadTo(513f, 356f, 535f, 334f)
                close()
                moveTo(596.5f, 716.5f)
                quadTo(644f, 669f, 644f, 600f)
                quadTo(644f, 531f, 596.5f, 483.5f)
                quadTo(549f, 436f, 480f, 436f)
                quadTo(411f, 436f, 363.5f, 483.5f)
                quadTo(316f, 531f, 316f, 600f)
                quadTo(316f, 669f, 363.5f, 716.5f)
                quadTo(411f, 764f, 480f, 764f)
                quadTo(549f, 764f, 596.5f, 716.5f)
                close()
                moveTo(406.5f, 673.5f)
                quadTo(376f, 643f, 376f, 600f)
                quadTo(376f, 557f, 406.5f, 526.5f)
                quadTo(437f, 496f, 480f, 496f)
                quadTo(523f, 496f, 553.5f, 526.5f)
                quadTo(584f, 557f, 584f, 600f)
                quadTo(584f, 643f, 553.5f, 673.5f)
                quadTo(523f, 704f, 480f, 704f)
                quadTo(437f, 704f, 406.5f, 673.5f)
                close()
            }
        }.build()
        return _Speaker!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker: ImageVector? = null
