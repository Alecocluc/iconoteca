package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewSidebar: ImageVector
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
                moveTo(707f, 333f)
                lineTo(707f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 333f)
                lineTo(707f, 333f)
                close()
                moveTo(707f, 567f)
                lineTo(707f, 393f)
                lineTo(880f, 393f)
                lineTo(880f, 567f)
                lineTo(707f, 567f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(647f, 160f)
                lineTo(647f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(707f, 800f)
                lineTo(707f, 627f)
                lineTo(880f, 627f)
                lineTo(880f, 800f)
                lineTo(707f, 800f)
                close()
            }
        }.build()
        return _ViewSidebar!!
    }

@Suppress("ObjectPropertyName")
private var _ViewSidebar: ImageVector? = null
