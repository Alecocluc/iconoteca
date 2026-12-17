package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Keyhole: ImageVector
    get() {
        if (_Keyhole != null) {
            return _Keyhole!!
        }
        _Keyhole = ImageVector.Builder(
            name = "Keyhole",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(0f, -144f)
                arcToRelative(44f, 44f, 0f, false, false, -32.94f, 73.16f)
                lineToRelative(-9.92f, 24.92f)
                arcTo(16f, 16f, 0f, false, false, 100f, 188f)
                horizontalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, false, 14.86f, -21.92f)
                lineToRelative(-9.92f, -24.92f)
                arcTo(44f, 44f, 0f, false, false, 128f, 68f)
                close()
                moveToRelative(7.59f, 74.38f)
                lineTo(144.2f, 164f)
                horizontalLineTo(111.8f)
                lineToRelative(8.61f, -21.62f)
                arcToRelative(12f, 12f, 0f, false, false, -4.11f, -14.16f)
                arcToRelative(20f, 20f, 0f, true, true, 23.4f, 0f)
                arcTo(12f, 12f, 0f, false, false, 135.59f, 142.38f)
                close()
            }
        }.build()
        return _Keyhole!!
    }

@Suppress("ObjectPropertyName")
private var _Keyhole: ImageVector? = null
