package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Car: ImageVector
    get() {
        if (_Car != null) {
            return _Car!!
        }
        _Car = ImageVector.Builder(
            name = "Car",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 114f)
                horizontalLineTo(227.9f)
                lineTo(199.59f, 50.31f)
                arcTo(14f, 14f, 0f, false, false, 186.8f, 42f)
                horizontalLineTo(69.2f)
                arcToRelative(14f, 14f, 0f, false, false, -12.79f, 8.31f)
                lineTo(28.1f, 114f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(26f)
                verticalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(190f)
                horizontalLineTo(178f)
                verticalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(126f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(67.37f, 55.19f)
                arcTo(2f, 2f, 0f, false, true, 69.2f, 54f)
                horizontalLineTo(186.8f)
                arcToRelative(2f, 2f, 0f, false, true, 1.83f, 1.19f)
                lineTo(214.77f, 114f)
                horizontalLineTo(41.23f)
                close()
                moveTo(66f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineTo(66f)
                close()
                moveToRelative(150f, 2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 216f, 210f)
                close()
                moveToRelative(2f, -32f)
                horizontalLineTo(38f)
                verticalLineTo(126f)
                horizontalLineTo(218f)
                close()
                moveTo(58f, 152f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(64f)
                arcTo(6f, 6f, 0f, false, true, 58f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(176f)
                arcTo(6f, 6f, 0f, false, true, 170f, 152f)
                close()
            }
        }.build()
        return _Car!!
    }

@Suppress("ObjectPropertyName")
private var _Car: ImageVector? = null
