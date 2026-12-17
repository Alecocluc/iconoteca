package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Boot: ImageVector
    get() {
        if (_Boot != null) {
            return _Boot!!
        }
        _Boot = ImageVector.Builder(
            name = "Boot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 112f)
                horizontalLineTo(160f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -7.47f, 10.86f)
                curveToRelative(11.06f, 28.84f, 8.76f, 83.71f, -0.22f, 114.93f)
                arcTo(8.25f, 8.25f, 0f, false, false, 24f, 168f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(66.11f)
                arcToRelative(16f, 16f, 0f, false, false, 7.16f, -1.69f)
                lineTo(85.89f, 208f)
                horizontalLineToRelative(16.22f)
                lineToRelative(12.62f, 6.31f)
                arcToRelative(16f, 16f, 0f, false, false, 7.16f, 1.69f)
                horizontalLineToRelative(28.22f)
                arcToRelative(16f, 16f, 0f, false, false, 7.16f, -1.69f)
                lineTo(169.89f, 208f)
                horizontalLineToRelative(16.22f)
                lineToRelative(12.62f, 6.31f)
                arcToRelative(16f, 16f, 0f, false, false, 7.16f, 1.69f)
                horizontalLineTo(232f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(168f)
                arcTo(56.06f, 56.06f, 0f, false, false, 192f, 112f)
                close()
                moveTo(42.86f, 56f)
                horizontalLineTo(144f)
                verticalLineTo(80f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(40.07f, 40.07f, 0f, false, true, 39.2f, 32f)
                horizontalLineTo(42.25f)
                curveTo(49f, 129.16f, 50.41f, 85.83f, 42.86f, 56f)
                close()
                moveTo(232f, 200f)
                horizontalLineTo(205.89f)
                lineToRelative(-12.62f, -6.31f)
                arcToRelative(16f, 16f, 0f, false, false, -7.16f, -1.69f)
                horizontalLineTo(169.89f)
                arcToRelative(16f, 16f, 0f, false, false, -7.16f, 1.69f)
                lineTo(150.11f, 200f)
                horizontalLineTo(121.89f)
                lineToRelative(-12.62f, -6.31f)
                arcToRelative(16f, 16f, 0f, false, false, -7.16f, -1.69f)
                horizontalLineTo(85.89f)
                arcToRelative(16f, 16f, 0f, false, false, -7.16f, 1.69f)
                lineTo(66.11f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(176f)
                horizontalLineTo(232f)
                close()
            }
        }.build()
        return _Boot!!
    }

@Suppress("ObjectPropertyName")
private var _Boot: ImageVector? = null
