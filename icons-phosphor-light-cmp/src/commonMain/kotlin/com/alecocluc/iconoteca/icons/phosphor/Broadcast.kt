package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Broadcast: ImageVector
    get() {
        if (_Broadcast != null) {
            return _Broadcast!!
        }
        _Broadcast = ImageVector.Builder(
            name = "Broadcast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 90f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 128f, 90f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 154f)
                close()
                moveToRelative(78f, -26f)
                arcToRelative(77.74f, 77.74f, 0f, false, true, -19.86f, 52f)
                arcToRelative(6f, 6f, 0f, false, true, -8.94f, -8f)
                arcToRelative(65.93f, 65.93f, 0f, false, false, 0f, -88f)
                arcToRelative(6f, 6f, 0f, true, true, 8.94f, -8f)
                arcTo(77.74f, 77.74f, 0f, false, true, 206f, 128f)
                close()
                moveTo(67.18f, 102.31f)
                arcTo(65.93f, 65.93f, 0f, false, false, 78.8f, 172f)
                arcToRelative(6f, 6f, 0f, false, true, -0.47f, 8.47f)
                arcToRelative(6f, 6f, 0f, false, true, -8.47f, -0.47f)
                arcToRelative(77.93f, 77.93f, 0f, false, true, 0f, -104f)
                arcToRelative(6f, 6f, 0f, true, true, 8.94f, 8f)
                arcTo(66.21f, 66.21f, 0f, false, false, 67.18f, 102.31f)
                close()
                moveTo(246f, 128f)
                arcToRelative(117.71f, 117.71f, 0f, false, true, -33.71f, 82.58f)
                arcToRelative(6f, 6f, 0f, false, true, -8.58f, -8.4f)
                arcToRelative(105.88f, 105.88f, 0f, false, false, 0f, -148.36f)
                arcToRelative(6f, 6f, 0f, false, true, 8.58f, -8.4f)
                arcTo(117.71f, 117.71f, 0f, false, true, 246f, 128f)
                close()
                moveTo(52.29f, 202.18f)
                arcToRelative(6f, 6f, 0f, false, true, -8.58f, 8.4f)
                arcToRelative(117.92f, 117.92f, 0f, false, true, 0f, -165.16f)
                arcToRelative(6f, 6f, 0f, true, true, 8.58f, 8.4f)
                arcToRelative(105.88f, 105.88f, 0f, false, false, 0f, 148.36f)
                close()
            }
        }.build()
        return _Broadcast!!
    }

@Suppress("ObjectPropertyName")
private var _Broadcast: ImageVector? = null
