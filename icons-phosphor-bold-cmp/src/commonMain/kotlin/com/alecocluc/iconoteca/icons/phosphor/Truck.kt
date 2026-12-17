package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Truck: ImageVector
    get() {
        if (_Truck != null) {
            return _Truck!!
        }
        _Truck = ImageVector.Builder(
            name = "Truck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.14f, 115.54f)
                lineToRelative(-14f, -35f)
                arcTo(19.89f, 19.89f, 0f, false, false, 218.58f, 68f)
                horizontalLineTo(188f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(24f)
                arcTo(20f, 20f, 0f, false, false, 4f, 72f)
                verticalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(38.06f)
                arcToRelative(36f, 36f, 0f, false, false, 67.88f, 0f)
                horizontalLineToRelative(44.12f)
                arcToRelative(36f, 36f, 0f, false, false, 67.88f, 0f)
                horizontalLineTo(232f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(120f)
                arcTo(21.7f, 21.7f, 0f, false, false, 251.14f, 115.54f)
                close()
                moveTo(188f, 92f)
                horizontalLineToRelative(27.88f)
                lineToRelative(6.4f, 16f)
                horizontalLineTo(188f)
                close()
                moveTo(72f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 72f, 204f)
                close()
                moveToRelative(92f, -41.92f)
                arcTo(36.32f, 36.32f, 0f, false, false, 150.06f, 180f)
                horizontalLineTo(105.94f)
                arcToRelative(36f, 36f, 0f, false, false, -67.88f, 0f)
                horizontalLineTo(28f)
                verticalLineTo(140f)
                horizontalLineTo(164f)
                close()
                moveTo(164f, 116f)
                horizontalLineTo(28f)
                verticalLineTo(76f)
                horizontalLineTo(164f)
                close()
                moveToRelative(20f, 88f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 184f, 204f)
                close()
                moveToRelative(44f, -24f)
                horizontalLineTo(217.94f)
                arcTo(36.09f, 36.09f, 0f, false, false, 188f, 156.23f)
                verticalLineTo(132f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null
