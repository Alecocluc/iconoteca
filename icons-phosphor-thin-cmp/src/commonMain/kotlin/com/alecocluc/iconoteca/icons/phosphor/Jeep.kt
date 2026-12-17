package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Jeep: ImageVector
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
                moveTo(240f, 100f)
                horizontalLineTo(227.23f)
                lineToRelative(-10f, -46.51f)
                arcTo(12.07f, 12.07f, 0f, false, false, 205.53f, 44f)
                horizontalLineTo(50.47f)
                arcToRelative(12.07f, 12.07f, 0f, false, false, -11.74f, 9.49f)
                lineTo(28.77f, 100f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(28f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180f)
                horizontalLineTo(180f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(108f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(46.56f, 55.16f)
                arcTo(4f, 4f, 0f, false, true, 50.47f, 52f)
                horizontalLineTo(205.53f)
                arcToRelative(4f, 4f, 0f, false, true, 3.91f, 3.16f)
                lineTo(219.05f, 100f)
                horizontalLineTo(37f)
                close()
                moveTo(68f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(180f)
                horizontalLineTo(68f)
                close()
                moveToRelative(148f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(180f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(28f)
                arcTo(4f, 4f, 0f, false, true, 216f, 212f)
                close()
                moveToRelative(4f, -40f)
                horizontalLineTo(148f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(36f)
                horizontalLineTo(116f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(36f)
                horizontalLineTo(36f)
                verticalLineTo(108f)
                horizontalLineTo(220f)
                close()
                moveTo(60f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 60f, 140f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 140f)
                close()
            }
        }.build()
        return _Jeep!!
    }

@Suppress("ObjectPropertyName")
private var _Jeep: ImageVector? = null
