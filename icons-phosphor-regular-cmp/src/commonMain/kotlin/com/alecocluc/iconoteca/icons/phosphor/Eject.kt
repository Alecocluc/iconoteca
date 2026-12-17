package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 160f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(176f)
                arcTo(16f, 16f, 0f, false, false, 208f, 160f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(48f)
                verticalLineTo(176f)
                horizontalLineTo(208f)
                close()
                moveTo(48.24f, 144f)
                horizontalLineTo(207.76f)
                arcToRelative(16.18f, 16.18f, 0f, false, false, 14.93f, -9.76f)
                arcToRelative(15.59f, 15.59f, 0f, false, false, -3.1f, -17.12f)
                lineTo(145.86f, 39.61f)
                arcToRelative(24.76f, 24.76f, 0f, false, false, -35.72f, 0f)
                lineTo(36.41f, 117.12f)
                horizontalLineToRelative(0f)
                arcToRelative(15.59f, 15.59f, 0f, false, false, -3.1f, 17.12f)
                arcTo(16.18f, 16.18f, 0f, false, false, 48.24f, 144f)
                close()
                moveToRelative(73.49f, -93.36f)
                arcToRelative(8.77f, 8.77f, 0f, false, true, 12.54f, 0f)
                lineTo(207.85f, 128f)
                horizontalLineTo(48.14f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
