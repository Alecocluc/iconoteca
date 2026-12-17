package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Radioactive: ImageVector
    get() {
        if (_Radioactive != null) {
            return _Radioactive!!
        }
        _Radioactive = ImageVector.Builder(
            name = "Radioactive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 112f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 112f)
                close()
                moveTo(96f, 128f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(44.47f)
                arcToRelative(83.88f, 83.88f, 0f, false, true, 31.2f, -54.11f)
                lineTo(95.38f, 96f)
                arcToRelative(12f, 12f, 0f, true, false, 20.78f, -12f)
                lineToRelative(-22f, -38f)
                arcToRelative(20f, 20f, 0f, false, false, -28.87f, -6.34f)
                arcToRelative(107.85f, 107.85f, 0f, false, false, -45.26f, 78.4f)
                arcToRelative(20.22f, 20.22f, 0f, false, false, 5.21f, 15.43f)
                arcTo(20f, 20f, 0f, false, false, 40f, 140f)
                horizontalLineTo(84f)
                arcTo(12f, 12f, 0f, false, false, 96f, 128f)
                close()
                moveToRelative(139.92f, -9.94f)
                arcToRelative(107.81f, 107.81f, 0f, false, false, -45.26f, -78.39f)
                arcTo(20f, 20f, 0f, false, false, 161.79f, 46f)
                lineTo(139.84f, 84f)
                arcToRelative(12f, 12f, 0f, false, false, 20.78f, 12f)
                lineToRelative(19.71f, -34.13f)
                arcTo(83.88f, 83.88f, 0f, false, true, 211.53f, 116f)
                horizontalLineTo(172f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 14.71f, -6.51f)
                arcTo(20.22f, 20.22f, 0f, false, false, 235.92f, 118.06f)
                close()
                moveTo(160.4f, 160.11f)
                arcToRelative(12f, 12f, 0f, false, false, -20.79f, 12f)
                lineTo(159.19f, 206f)
                arcToRelative(84.33f, 84.33f, 0f, false, true, -62.38f, 0f)
                lineToRelative(19.58f, -33.91f)
                arcToRelative(12f, 12f, 0f, false, false, -20.79f, -12f)
                lineToRelative(-21.82f, 37.8f)
                arcToRelative(20f, 20f, 0f, false, false, 8.91f, 28.15f)
                arcToRelative(108.24f, 108.24f, 0f, false, false, 90.62f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, 8.91f, -28.15f)
                close()
            }
        }.build()
        return _Radioactive!!
    }

@Suppress("ObjectPropertyName")
private var _Radioactive: ImageVector? = null
