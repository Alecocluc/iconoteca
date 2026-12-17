package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeOff16: ImageVector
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
                lineTo(7.88f, 8.6f)
                lineTo(6.06f, 12.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.4f)
                lineToRelative(1.99f, -4.47f)
                lineToRelative(-5.98f, -5.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(2.48f, 4.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.74f, 0.66f)
                lineTo(2.67f, 8f)
                lineToRelative(1.7f, 1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, 0.66f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.66f)
                lineToRelative(2f, -2.25f)
                close()
                moveToRelative(8.04f, -0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.04f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.66f)
                lineToRelative(-1.84f, 2.08f)
                lineToRelative(-0.71f, -0.71f)
                lineTo(13.33f, 8f)
                lineToRelative(-1.7f, -1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, -0.7f)
                close()
                moveTo(9.14f, 3.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.92f, 0.4f)
                lineToRelative(-1.3f, 2.93f)
                lineTo(8f, 5.88f)
                lineTo(9.14f, 3.3f)
                close()
            }
        }.build()
        return _CodeOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff16: ImageVector? = null
