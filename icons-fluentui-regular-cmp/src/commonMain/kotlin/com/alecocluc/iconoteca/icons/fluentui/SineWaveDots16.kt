package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SineWaveDots16: ImageVector
    get() {
        if (_SineWaveDots16 != null) {
            return _SineWaveDots16!!
        }
        _SineWaveDots16 = ImageVector.Builder(
            name = "SineWaveDots16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.62f, 1f)
                curveToRelative(0.57f, 0f, 1f, 0.34f, 1.3f, 0.77f)
                curveToRelative(0.3f, 0.42f, 0.53f, 1f, 0.71f, 1.62f)
                curveToRelative(0.37f, 1.26f, 0.62f, 2.92f, 0.86f, 4.54f)
                curveToRelative(0.25f, 1.63f, 0.49f, 3.22f, 0.84f, 4.4f)
                curveToRelative(0.17f, 0.59f, 0.36f, 1.03f, 0.56f, 1.32f)
                curveToRelative(0.2f, 0.29f, 0.37f, 0.35f, 0.5f, 0.35f)
                curveToRelative(0.1f, 0f, 0.24f, -0.05f, 0.4f, -0.25f)
                curveToRelative(0.18f, -0.2f, 0.35f, -0.53f, 0.5f, -0.98f)
                curveToRelative(0.29f, -0.8f, 0.5f, -1.86f, 0.7f, -3.05f)
                arcTo(2f, 2f, 0f, true, true, 13f, 10f)
                horizontalLineToRelative(-0.04f)
                curveToRelative(-0.2f, 1.15f, -0.42f, 2.25f, -0.72f, 3.1f)
                curveToRelative(-0.18f, 0.5f, -0.4f, 0.96f, -0.68f, 1.3f)
                curveToRelative(-0.29f, 0.34f, -0.68f, 0.6f, -1.18f, 0.6f)
                curveToRelative(-0.57f, 0f, -1f, -0.34f, -1.3f, -0.77f)
                curveToRelative(-0.3f, -0.42f, -0.53f, -1f, -0.71f, -1.62f)
                curveToRelative(-0.37f, -1.26f, -0.62f, -2.92f, -0.86f, -4.54f)
                arcToRelative(36.04f, 36.04f, 0f, false, false, -0.84f, -4.4f)
                arcToRelative(4.67f, 4.67f, 0f, false, false, -0.56f, -1.32f)
                curveTo(5.9f, 2.06f, 5.74f, 2f, 5.6f, 2f)
                curveToRelative(-0.1f, 0f, -0.24f, 0.05f, -0.4f, 0.25f)
                curveToRelative(-0.18f, 0.2f, -0.35f, 0.53f, -0.5f, 0.98f)
                curveToRelative(-0.3f, 0.8f, -0.5f, 1.86f, -0.7f, 3.05f)
                arcTo(2f, 2f, 0f, true, true, 3f, 6f)
                horizontalLineToRelative(0.04f)
                curveToRelative(0.2f, -1.15f, 0.42f, -2.25f, 0.72f, -3.1f)
                curveToRelative(0.18f, -0.5f, 0.4f, -0.96f, 0.68f, -1.3f)
                curveToRelative(0.29f, -0.34f, 0.68f, -0.6f, 1.18f, -0.6f)
                close()
                moveTo(3f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _SineWaveDots16!!
    }

@Suppress("ObjectPropertyName")
private var _SineWaveDots16: ImageVector? = null
