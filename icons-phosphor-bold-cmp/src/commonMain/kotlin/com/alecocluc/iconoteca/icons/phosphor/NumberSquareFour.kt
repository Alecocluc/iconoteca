package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareFour: ImageVector
    get() {
        if (_NumberSquareFour != null) {
            return _NumberSquareFour!!
        }
        _NumberSquareFour = ImageVector.Builder(
            name = "NumberSquareFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(86.2f, 150.93f)
                arcTo(12f, 12f, 0f, false, true, 84.68f, 140f)
                lineToRelative(24f, -68f)
                arcToRelative(12f, 12f, 0f, true, true, 22.64f, 8f)
                lineTo(113f, 132f)
                horizontalLineToRelative(19f)
                verticalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 86.2f, 150.93f)
                close()
            }
        }.build()
        return _NumberSquareFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareFour: ImageVector? = null
