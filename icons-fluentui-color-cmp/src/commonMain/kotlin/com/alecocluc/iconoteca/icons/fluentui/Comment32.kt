package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Comment32: ImageVector
    get() {
        if (_Comment32 != null) {
            return _Comment32!!
        }
        _Comment32 = ImageVector.Builder(
            name = "Comment32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-4.4587f, -5.3298f), radius = 50.8108f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.08f)
                arcToRelative(2f, 2f, 0f, false, false, 3.3f, 1.52f)
                lineToRelative(6.57f, -5.6f)
                horizontalLineToRelative(7.63f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-12f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 3f)
                horizontalLineToRelative(-19f)
                close()
            }
        }.build()
        return _Comment32!!
    }

@Suppress("ObjectPropertyName")
private var _Comment32: ImageVector? = null
