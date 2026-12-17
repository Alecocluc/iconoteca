package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Boot: ImageVector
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
                moveTo(192f, 114f)
                horizontalLineTo(158f)
                verticalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -5.6f, 8.15f)
                curveToRelative(9f, 23.44f, 11.13f, 76.92f, -0.17f, 116.19f)
                arcTo(6.21f, 6.21f, 0f, false, false, 26f, 168f)
                verticalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(66.11f)
                arcToRelative(14f, 14f, 0f, false, false, 6.26f, -1.48f)
                lineTo(85f, 206.21f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, -0.21f)
                horizontalLineToRelative(16.22f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, 0.21f)
                lineToRelative(12.62f, 6.31f)
                arcToRelative(14f, 14f, 0f, false, false, 6.26f, 1.48f)
                horizontalLineToRelative(28.22f)
                arcToRelative(14f, 14f, 0f, false, false, 6.26f, -1.48f)
                lineTo(169f, 206.21f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, -0.21f)
                horizontalLineToRelative(16.22f)
                arcToRelative(2f, 2f, 0f, false, true, 0.9f, 0.21f)
                lineToRelative(12.62f, 6.31f)
                arcToRelative(14f, 14f, 0f, false, false, 6.26f, 1.48f)
                horizontalLineTo(232f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(168f)
                arcTo(54.06f, 54.06f, 0f, false, false, 192f, 114f)
                close()
                moveTo(40.27f, 54f)
                horizontalLineTo(144f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(82f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(20f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(42.05f, 42.05f, 0f, false, true, 41.56f, 36f)
                horizontalLineTo(39.75f)
                curveTo(47.11f, 130.44f, 48.71f, 84.31f, 40.27f, 54f)
                close()
                moveTo(234f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(205.89f)
                arcToRelative(2f, 2f, 0f, false, true, -0.9f, -0.21f)
                lineToRelative(-12.62f, -6.31f)
                arcToRelative(14f, 14f, 0f, false, false, -6.26f, -1.48f)
                horizontalLineTo(169.89f)
                arcToRelative(14f, 14f, 0f, false, false, -6.26f, 1.48f)
                lineTo(151f, 201.79f)
                arcToRelative(2f, 2f, 0f, false, true, -0.9f, 0.21f)
                horizontalLineTo(121.89f)
                arcToRelative(2f, 2f, 0f, false, true, -0.9f, -0.21f)
                lineToRelative(-12.62f, -6.31f)
                arcToRelative(14f, 14f, 0f, false, false, -6.26f, -1.48f)
                horizontalLineTo(85.89f)
                arcToRelative(14f, 14f, 0f, false, false, -6.26f, 1.48f)
                lineTo(67f, 201.79f)
                arcToRelative(2f, 2f, 0f, false, true, -0.9f, 0.21f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(174f)
                horizontalLineTo(234f)
                close()
            }
        }.build()
        return _Boot!!
    }

@Suppress("ObjectPropertyName")
private var _Boot: ImageVector? = null
