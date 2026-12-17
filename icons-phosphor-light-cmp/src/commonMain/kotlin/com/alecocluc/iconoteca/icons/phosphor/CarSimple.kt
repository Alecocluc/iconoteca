package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CarSimple: ImageVector
    get() {
        if (_CarSimple != null) {
            return _CarSimple!!
        }
        _CarSimple = ImageVector.Builder(
            name = "CarSimple",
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
                moveTo(218f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(24f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(126f)
                horizontalLineTo(218f)
                close()
            }
        }.build()
        return _CarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CarSimple: ImageVector? = null
