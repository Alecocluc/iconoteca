package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HighlightMouseCursor: ImageVector
    get() {
        if (_HighlightMouseCursor != null) {
            return _HighlightMouseCursor!!
        }
        _HighlightMouseCursor = ImageVector.Builder(
            name = "HighlightMouseCursor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(782f, 860f)
                lineTo(650f, 729f)
                lineTo(615f, 835f)
                quadTo(611f, 846f, 600f, 845.5f)
                quadTo(589f, 845f, 586f, 834f)
                lineTo(488f, 507f)
                quadTo(486f, 499f, 492.5f, 492.5f)
                quadTo(499f, 486f, 507f, 488f)
                lineTo(834f, 586f)
                quadTo(845f, 589f, 845.5f, 600f)
                quadTo(846f, 611f, 835f, 615f)
                lineTo(729f, 650f)
                lineTo(861f, 782f)
                quadTo(878f, 799f, 878f, 821f)
                quadTo(878f, 843f, 861f, 860f)
                quadTo(844f, 877f, 821.5f, 877f)
                quadTo(799f, 877f, 782f, 860f)
                close()
                moveTo(480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 234.5f, 716f)
                quadTo(329f, 811f, 468f, 819f)
                quadTo(481f, 820f, 489.5f, 829f)
                quadTo(498f, 838f, 498f, 851f)
                quadTo(498f, 863f, 489f, 871f)
                quadTo(480f, 879f, 468f, 879f)
                quadTo(387f, 877f, 316.5f, 845f)
                quadTo(246f, 813f, 193.5f, 759f)
                quadTo(141f, 705f, 110.5f, 633f)
                quadTo(80f, 561f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(643f, 80f, 758.5f, 192.5f)
                quadTo(874f, 305f, 879f, 468f)
                quadTo(879f, 480f, 871f, 488f)
                quadTo(863f, 496f, 851f, 497f)
                quadTo(838f, 498f, 829f, 489.5f)
                quadTo(820f, 481f, 819f, 468f)
                quadTo(809f, 328f, 716f, 234f)
                quadTo(623f, 140f, 480f, 140f)
                close()
            }
        }.build()
        return _HighlightMouseCursor!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightMouseCursor: ImageVector? = null
