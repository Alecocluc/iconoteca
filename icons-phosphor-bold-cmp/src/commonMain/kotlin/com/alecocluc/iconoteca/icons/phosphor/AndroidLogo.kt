package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AndroidLogo: ImageVector
    get() {
        if (_AndroidLogo != null) {
            return _AndroidLogo!!
        }
        _AndroidLogo = ImageVector.Builder(
            name = "AndroidLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 156f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 156f)
                close()
                moveTo(92f, 140f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 92f, 140f)
                close()
                moveToRelative(152f, 28f)
                verticalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(169.13f)
                arcTo(117.35f, 117.35f, 0f, false, true, 45.72f, 86.69f)
                lineTo(23.51f, 64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(64.3f, 71.33f)
                arcTo(114.35f, 114.35f, 0f, false, true, 127.59f, 52f)
                horizontalLineTo(128f)
                arcToRelative(115.15f, 115.15f, 0f, false, true, 63.89f, 19.14f)
                lineToRelative(23.62f, -23.63f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-22f, 22f)
                arcTo(115.18f, 115.18f, 0f, false, true, 244f, 168f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(92f, 92f, 0f, false, false, -92.33f, -92f)
                curveTo(77.12f, 76.18f, 36f, 118f, 36f, 169.13f)
                verticalLineTo(188f)
                horizontalLineTo(220f)
                close()
            }
        }.build()
        return _AndroidLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidLogo: ImageVector? = null
