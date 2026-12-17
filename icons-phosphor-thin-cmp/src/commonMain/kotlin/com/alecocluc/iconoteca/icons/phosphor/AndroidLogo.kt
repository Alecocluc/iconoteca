package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AndroidLogo: ImageVector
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
                moveTo(172f, 156f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 172f, 156f)
                close()
                moveToRelative(-80f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 92f, 148f)
                close()
                moveToRelative(144f, 20f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(169.13f)
                arcTo(109.43f, 109.43f, 0f, false, true, 57.18f, 86.84f)
                lineToRelative(-28f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(63.41f, 81.75f)
                arcTo(106.63f, 106.63f, 0f, false, true, 127.62f, 60f)
                horizontalLineTo(128f)
                arcToRelative(107.16f, 107.16f, 0f, false, true, 64.78f, 21.57f)
                lineToRelative(28.39f, -28.4f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(199f, 86.64f)
                curveToRelative(1.78f, 1.56f, 3.52f, 3.17f, 5.21f, 4.86f)
                arcTo(107.25f, 107.25f, 0f, false, true, 236f, 168f)
                close()
                moveToRelative(-8f, 0f)
                arcTo(100f, 100f, 0f, false, false, 128f, 68f)
                horizontalLineToRelative(-0.35f)
                curveTo(72.7f, 68.19f, 28f, 113.56f, 28f, 169.13f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _AndroidLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidLogo: ImageVector? = null
