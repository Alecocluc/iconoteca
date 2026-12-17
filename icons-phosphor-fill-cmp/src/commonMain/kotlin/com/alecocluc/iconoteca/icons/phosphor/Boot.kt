package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Boot: ImageVector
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
                horizontalLineTo(112.27f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, -8.25f, -7.47f)
                arcTo(8f, 8f, 0f, false, true, 112f, 96f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(84f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(112.27f)
                arcTo(8.17f, 8.17f, 0f, false, true, 104f, 72.53f)
                arcTo(8f, 8f, 0f, false, true, 112f, 64f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(32.22f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, -5.08f, 1.64f)
                arcToRelative(8f, 8f, 0f, false, false, -2.61f, 9.22f)
                curveToRelative(11.06f, 28.84f, 8.76f, 83.71f, -0.22f, 114.93f)
                arcTo(8f, 8f, 0f, false, false, 24f, 168f)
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
                arcTo(56f, 56f, 0f, false, false, 192f, 112f)
                close()
                moveToRelative(40f, 88f)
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
