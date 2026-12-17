package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewSidebar: ImageVector
    get() {
        if (_ViewSidebar != null) {
            return _ViewSidebar!!
        }
        _ViewSidebar = ImageVector.Builder(
            name = "ViewSidebar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(683f, 357f)
                lineTo(820f, 357f)
                lineTo(820f, 220f)
                lineTo(683f, 220f)
                lineTo(683f, 357f)
                close()
                moveTo(683f, 543f)
                lineTo(820f, 543f)
                lineTo(820f, 417f)
                lineTo(683f, 417f)
                lineTo(683f, 543f)
                close()
                moveTo(140f, 740f)
                lineTo(623f, 740f)
                lineTo(623f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(683f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 603f)
                lineTo(683f, 603f)
                lineTo(683f, 740f)
                close()
            }
        }.build()
        return _ViewSidebar!!
    }

@Suppress("ObjectPropertyName")
private var _ViewSidebar: ImageVector? = null
