package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GameStickL3: ImageVector
    get() {
        if (_GameStickL3 != null) {
            return _GameStickL3!!
        }
        _GameStickL3 = ImageVector.Builder(
            name = "GameStickL3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 174f)
                lineTo(380f, 41f)
                lineTo(580f, 41f)
                lineTo(480f, 174f)
                close()
                moveTo(674f, 684f)
                lineTo(674f, 820f)
                quadTo(674f, 845f, 656.5f, 862.5f)
                quadTo(639f, 880f, 614f, 880f)
                lineTo(345f, 880f)
                quadTo(320f, 880f, 302.5f, 862.5f)
                quadTo(285f, 845f, 285f, 820f)
                lineTo(285f, 684f)
                quadTo(193f, 653f, 136.5f, 598.5f)
                quadTo(80f, 544f, 80f, 477f)
                quadTo(80f, 378f, 196.5f, 309f)
                quadTo(313f, 240f, 480f, 240f)
                quadTo(647f, 240f, 763.5f, 309f)
                quadTo(880f, 378f, 880f, 477f)
                quadTo(880f, 544f, 823.5f, 599f)
                quadTo(767f, 654f, 674f, 684f)
                close()
                moveTo(447f, 580f)
                lineTo(534f, 580f)
                quadTo(540f, 580f, 544f, 575.5f)
                quadTo(548f, 571f, 548f, 565f)
                quadTo(548f, 559f, 543.5f, 554.5f)
                quadTo(539f, 550f, 533f, 550f)
                lineTo(462f, 550f)
                lineTo(462f, 390f)
                quadTo(462f, 384f, 457.5f, 379.5f)
                quadTo(453f, 375f, 447f, 375f)
                quadTo(441f, 375f, 436.5f, 379.5f)
                quadTo(432f, 384f, 432f, 390f)
                lineTo(432f, 565f)
                quadTo(432f, 571f, 436.5f, 575.5f)
                quadTo(441f, 580f, 447f, 580f)
                close()
            }
        }.build()
        return _GameStickL3!!
    }

@Suppress("ObjectPropertyName")
private var _GameStickL3: ImageVector? = null
