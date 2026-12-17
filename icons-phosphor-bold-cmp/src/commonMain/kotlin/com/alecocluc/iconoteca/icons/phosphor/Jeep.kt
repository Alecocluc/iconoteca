package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Jeep: ImageVector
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
                moveTo(240f, 92f)
                horizontalLineToRelative(-6.3f)
                lineToRelative(-8.61f, -40.19f)
                arcTo(20.11f, 20.11f, 0f, false, false, 205.53f, 36f)
                horizontalLineTo(50.47f)
                arcTo(20.11f, 20.11f, 0f, false, false, 30.91f, 51.81f)
                lineTo(22.3f, 92f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(92f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(188f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(116f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(53.7f, 60f)
                horizontalLineTo(202.3f)
                lineToRelative(6.86f, 32f)
                horizontalLineTo(46.84f)
                close()
                moveTo(60f, 204f)
                horizontalLineTo(44f)
                verticalLineTo(188f)
                horizontalLineTo(60f)
                close()
                moveToRelative(136f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(16f, -40f)
                horizontalLineTo(180f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(140f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(100f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                verticalLineTo(116f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _Jeep!!
    }

@Suppress("ObjectPropertyName")
private var _Jeep: ImageVector? = null
