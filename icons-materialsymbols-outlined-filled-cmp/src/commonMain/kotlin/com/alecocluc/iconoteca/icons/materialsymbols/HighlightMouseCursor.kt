package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HighlightMouseCursor: ImageVector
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
                moveTo(516f, 878f)
                quadTo(507f, 879f, 498f, 879.5f)
                quadTo(489f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 489f, 879.5f, 498f)
                quadTo(879f, 507f, 878f, 516f)
                lineTo(820f, 498f)
                lineTo(820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                lineTo(498f, 820f)
                lineTo(516f, 878f)
                close()
                moveTo(821f, 900f)
                lineTo(650f, 729f)
                lineTo(600f, 880f)
                lineTo(480f, 480f)
                lineTo(880f, 600f)
                lineTo(729f, 650f)
                lineTo(900f, 821f)
                lineTo(821f, 900f)
                close()
            }
        }.build()
        return _HighlightMouseCursor!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightMouseCursor: ImageVector? = null
