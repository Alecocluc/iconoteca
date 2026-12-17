package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsVolleyball: ImageVector
    get() {
        if (_SportsVolleyball != null) {
            return _SportsVolleyball!!
        }
        _SportsVolleyball = ImageVector.Builder(
            name = "SportsVolleyball",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(876f, 421f)
                lineTo(510f, 210f)
                lineTo(510f, 81f)
                quadTo(652f, 92f, 752.5f, 185.5f)
                quadTo(853f, 279f, 876f, 421f)
                close()
                moveTo(297f, 548f)
                lineTo(297f, 124f)
                quadTo(328f, 109f, 364f, 97f)
                quadTo(400f, 85f, 450f, 81f)
                lineTo(450f, 458f)
                lineTo(297f, 548f)
                close()
                moveTo(119f, 654f)
                quadTo(100f, 613f, 90f, 570.5f)
                quadTo(80f, 528f, 80f, 480f)
                quadTo(80f, 386f, 120.5f, 302.5f)
                quadTo(161f, 219f, 237f, 162f)
                lineTo(237f, 584f)
                lineTo(119f, 654f)
                close()
                moveTo(264f, 817f)
                quadTo(230f, 797f, 199f, 765.5f)
                quadTo(168f, 734f, 148f, 705f)
                lineTo(480f, 510f)
                lineTo(637f, 602f)
                lineTo(264f, 817f)
                close()
                moveTo(480f, 880f)
                quadTo(440f, 880f, 400.5f, 872f)
                quadTo(361f, 864f, 328f, 851f)
                lineTo(695f, 637f)
                lineTo(811f, 705f)
                quadTo(755f, 786f, 669f, 833f)
                quadTo(583f, 880f, 480f, 880f)
                close()
                moveTo(841f, 653f)
                lineTo(510f, 458f)
                lineTo(510f, 281f)
                lineTo(880f, 497f)
                quadTo(877f, 539f, 868f, 577f)
                quadTo(859f, 615f, 841f, 653f)
                close()
            }
        }.build()
        return _SportsVolleyball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsVolleyball: ImageVector? = null
