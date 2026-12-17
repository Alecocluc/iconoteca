package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOff16: ImageVector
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
                moveToRelative(12.36f, 13.06f)
                lineToRelative(1.79f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.48f, 3.49f)
                lineToRelative(-2.36f, 0.34f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineTo(8f, 12.35f)
                lineToRelative(3.04f, 1.6f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.32f, -0.88f)
                close()
                moveToRelative(-0.6f, -3.45f)
                lineToRelative(0.02f, 0.04f)
                lineTo(6.2f, 4.1f)
                lineTo(7.2f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.62f, 0f)
                lineToRelative(1.52f, 3.08f)
                lineToRelative(3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, 1.53f)
                lineToRelative(-2.46f, 2.4f)
                close()
            }
        }.build()
        return _StarOff16!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff16: ImageVector? = null
