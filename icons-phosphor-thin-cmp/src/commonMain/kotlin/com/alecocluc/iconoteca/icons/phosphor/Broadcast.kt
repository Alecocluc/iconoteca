package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Broadcast: ImageVector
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
                moveTo(128f, 92f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 92f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 156f)
                close()
                moveToRelative(76f, -28f)
                arcToRelative(75.74f, 75.74f, 0f, false, true, -19.35f, 50.67f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, -5.34f)
                arcToRelative(67.92f, 67.92f, 0f, false, false, 0f, -90.66f)
                arcToRelative(4f, 4f, 0f, false, true, 6f, -5.34f)
                arcTo(75.74f, 75.74f, 0f, false, true, 204f, 128f)
                close()
                moveTo(65.34f, 101.53f)
                arcToRelative(67.92f, 67.92f, 0f, false, false, 12f, 71.8f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, 5.34f)
                arcToRelative(75.93f, 75.93f, 0f, false, true, 0f, -101.34f)
                arcToRelative(4f, 4f, 0f, true, true, 6f, 5.34f)
                arcTo(68f, 68f, 0f, false, false, 65.34f, 101.53f)
                close()
                moveTo(244f, 128f)
                arcToRelative(115.68f, 115.68f, 0f, false, true, -33.14f, 81.18f)
                arcToRelative(4f, 4f, 0f, false, true, -5.72f, -5.6f)
                arcToRelative(107.89f, 107.89f, 0f, false, false, 0f, -151.16f)
                arcToRelative(4f, 4f, 0f, false, true, 5.72f, -5.6f)
                arcTo(115.68f, 115.68f, 0f, false, true, 244f, 128f)
                close()
                moveTo(50.86f, 203.58f)
                arcToRelative(4f, 4f, 0f, false, true, -5.72f, 5.6f)
                arcToRelative(115.91f, 115.91f, 0f, false, true, 0f, -162.36f)
                arcToRelative(4f, 4f, 0f, true, true, 5.72f, 5.6f)
                arcToRelative(107.89f, 107.89f, 0f, false, false, 0f, 151.16f)
                close()
            }
        }.build()
        return _Broadcast!!
    }

@Suppress("ObjectPropertyName")
private var _Broadcast: ImageVector? = null
