package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Comment16: ImageVector
    get() {
        if (_Comment16 != null) {
            return _Comment16!!
        }
        _Comment16 = ImageVector.Builder(
            name = "Comment16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-2.2344f, -1.9765f), radius = 24.7589f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 12f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.94f)
                curveToRelative(0f, 0.84f, 1f, 1.3f, 1.63f, 0.74f)
                lineTo(8.69f, 12f)
                horizontalLineToRelative(3.81f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 2f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Comment16!!
    }

@Suppress("ObjectPropertyName")
private var _Comment16: ImageVector? = null
