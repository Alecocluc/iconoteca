package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GlassCup: ImageVector
    get() {
        if (_GlassCup != null) {
            return _GlassCup!!
        }
        _GlassCup = ImageVector.Builder(
            name = "GlassCup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(262f, 880f)
                quadTo(239f, 880f, 221.66f, 865.07f)
                quadTo(204.31f, 850.14f, 202f, 827f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(758f, 827f)
                quadTo(755.69f, 850.14f, 738.34f, 865.07f)
                quadTo(721f, 880f, 698f, 880f)
                lineTo(262f, 880f)
                close()
                moveTo(250f, 710f)
                lineTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(710f, 710f)
                lineTo(250f, 710f)
                close()
                moveTo(243f, 649f)
                lineTo(717f, 649f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(243f, 649f)
                close()
                moveTo(250f, 820f)
                lineTo(710f, 820f)
                lineTo(250f, 820f)
                close()
            }
        }.build()
        return _GlassCup!!
    }

@Suppress("ObjectPropertyName")
private var _GlassCup: ImageVector? = null
