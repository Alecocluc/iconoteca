package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOff16: ImageVector
    get() {
        if (_StarOff16 != null) {
            return _StarOff16!!
        }
        _StarOff16 = ImageVector.Builder(
            name = "StarOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.36f, 13.06f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.32f, 0.89f)
                lineTo(8f, 12.35f)
                lineToRelative(-3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, -0.95f)
                lineToRelative(0.57f, -3.39f)
                lineToRelative(-2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, -1.53f)
                lineToRelative(2.36f, -0.34f)
                lineToRelative(-3.48f, -3.49f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.8f, -1.79f)
                close()
                moveToRelative(-1.22f, -1.22f)
                lineTo(5.5f, 6.22f)
                lineToRelative(-2.9f, 0.42f)
                lineToRelative(2.36f, 2.3f)
                curveToRelative(0.21f, 0.2f, 0.3f, 0.5f, 0.26f, 0.79f)
                lineToRelative(-0.56f, 3.24f)
                lineToRelative(2.91f, -1.53f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.84f, 0f)
                lineToRelative(2.9f, 1.53f)
                lineToRelative(-0.18f, -1.13f)
                close()
                moveToRelative(2.25f, -5.2f)
                lineToRelative(-2.35f, 2.28f)
                lineToRelative(0.74f, 0.73f)
                lineToRelative(-0.01f, -0.04f)
                lineToRelative(2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, -1.53f)
                lineToRelative(-3.4f, -0.5f)
                lineTo(8.8f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.62f, 0f)
                lineToRelative(-0.98f, 2f)
                lineToRelative(0.75f, 0.74f)
                lineTo(8f, 2.73f)
                lineToRelative(1.46f, 2.94f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.67f, 0.5f)
                lineToRelative(3.26f, 0.47f)
                close()
            }
        }.build()
        return _StarOff16!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff16: ImageVector? = null
