package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Keyhole: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(0f, -144f)
                arcToRelative(40f, 40f, 0f, false, false, -28.28f, 68.28f)
                lineTo(88.86f, 167.56f)
                arcTo(12f, 12f, 0f, false, false, 100f, 184f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 11.14f, -16.44f)
                lineToRelative(-10.86f, -27.28f)
                arcTo(40f, 40f, 0f, false, false, 128f, 72f)
                close()
                moveToRelative(11.31f, 68.9f)
                lineTo(150.1f, 168f)
                horizontalLineTo(105.9f)
                lineToRelative(10.79f, -27.1f)
                arcToRelative(8f, 8f, 0f, false, false, -2.74f, -9.44f)
                arcToRelative(24f, 24f, 0f, true, true, 28.1f, 0f)
                arcTo(8f, 8f, 0f, false, false, 139.31f, 140.9f)
                close()
                moveToRelative(13f, 32.58f)
                close()
            }
        }.build()
        return _Keyhole!!
    }

@Suppress("ObjectPropertyName")
private var _Keyhole: ImageVector? = null
