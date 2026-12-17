package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Jeep: ImageVector
    get() {
        if (_Jeep != null) {
            return _Jeep!!
        }
        _Jeep = ImageVector.Builder(
            name = "Jeep",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 98f)
                horizontalLineTo(228.85f)
                lineToRelative(-9.63f, -44.93f)
                arcTo(14.06f, 14.06f, 0f, false, false, 205.53f, 42f)
                horizontalLineTo(50.47f)
                arcTo(14.06f, 14.06f, 0f, false, false, 36.78f, 53.07f)
                lineTo(27.15f, 98f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(26f)
                verticalLineToRelative(98f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(182f)
                horizontalLineTo(178f)
                verticalLineToRelative(26f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(110f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(48.51f, 55.58f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -1.58f)
                horizontalLineTo(205.53f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 1.58f)
                lineTo(216.58f, 98f)
                horizontalLineTo(39.42f)
                close()
                moveTo(66f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(182f)
                horizontalLineTo(66f)
                close()
                moveToRelative(150f, 2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(182f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(26f)
                arcTo(2f, 2f, 0f, false, true, 216f, 210f)
                close()
                moveToRelative(2f, -40f)
                horizontalLineTo(150f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(34f)
                horizontalLineTo(118f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(34f)
                horizontalLineTo(38f)
                verticalLineTo(110f)
                horizontalLineTo(218f)
                close()
                moveTo(58f, 140f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 58f, 140f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 178f, 140f)
                close()
            }
        }.build()
        return _Jeep!!
    }

@Suppress("ObjectPropertyName")
private var _Jeep: ImageVector? = null
