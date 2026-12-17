package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.StickyNote2: ImageVector
    get() {
        if (_StickyNote2 != null) {
            return _StickyNote2!!
        }
        _StickyNote2 = ImageVector.Builder(
            name = "StickyNote2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.99f, 3f)
                lineTo(3f, 21f)
                horizontalLineToRelative(12f)
                lineToRelative(6f, -6f)
                verticalLineTo(3f)
                horizontalLineTo(2.99f)
                close()
                moveTo(7f, 8f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineTo(8f)
                close()
                moveToRelative(5f, 6f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(2f, 5.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(5.5f)
                lineTo(14f, 19.5f)
                close()
            }
        }.build()
        return _StickyNote2!!
    }

@Suppress("ObjectPropertyName")
private var _StickyNote2: ImageVector? = null
