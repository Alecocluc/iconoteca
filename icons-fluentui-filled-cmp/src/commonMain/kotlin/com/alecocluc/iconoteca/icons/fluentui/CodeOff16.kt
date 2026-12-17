package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeOff16: ImageVector
    get() {
        if (_CodeOff16 != null) {
            return _CodeOff16!!
        }
        _CodeOff16 = ImageVector.Builder(
            name = "CodeOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.07f, 8.78f)
                lineTo(6.3f, 12.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.6f)
                lineToRelative(2.03f, -4.56f)
                lineTo(4.6f, 5.32f)
                curveToRelative(0.2f, 0.28f, 0.19f, 0.66f, -0.05f, 0.93f)
                lineTo(3f, 8f)
                lineToRelative(1.56f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, 1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.12f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(11.5f, 5.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.06f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-1.85f, 2.08f)
                lineToRelative(-1.07f, -1.06f)
                lineTo(13f, 8f)
                lineToRelative(-1.56f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.06f, -1.06f)
                close()
                moveToRelative(-2.59f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.38f, 0.61f)
                lineTo(8.94f, 6.82f)
                lineTo(7.81f, 5.68f)
                lineTo(8.9f, 3.2f)
                close()
            }
        }.build()
        return _CodeOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff16: ImageVector? = null
