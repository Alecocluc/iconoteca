package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Directions16: ImageVector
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
                moveToRelative(2.83f, 0.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                lineToRelative(5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-5f, -5f)
                close()
                moveToRelative(-0.41f, 2.72f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(9.29f, 7f)
                horizontalLineTo(8.5f)
                curveTo(7.67f, 7f, 7f, 7.67f, 7f, 8.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 6f)
                horizontalLineToRelative(0.8f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Directions16!!
    }

@Suppress("ObjectPropertyName")
private var _Directions16: ImageVector? = null
