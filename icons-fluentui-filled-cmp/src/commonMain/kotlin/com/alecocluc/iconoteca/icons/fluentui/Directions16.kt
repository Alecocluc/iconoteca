package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Directions16: ImageVector
    get() {
        if (_Directions16 != null) {
            return _Directions16!!
        }
        _Directions16 = ImageVector.Builder(
            name = "Directions16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.23f, 1.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 3.54f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(3.12f, 3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                horizontalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 8.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2f)
                curveTo(7f, 7.67f, 7.67f, 7f, 8.5f, 7f)
                horizontalLineToRelative(0.8f)
                lineToRelative(-0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                close()
            }
        }.build()
        return _Directions16!!
    }

@Suppress("ObjectPropertyName")
private var _Directions16: ImageVector? = null
