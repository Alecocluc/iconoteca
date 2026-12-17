package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Code16: ImageVector
    get() {
        if (_Code16 != null) {
            return _Code16!!
        }
        _Code16 = ImageVector.Builder(
            name = "Code16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.8f, 3.04f)
                curveToRelative(0.26f, 0.12f, 0.37f, 0.41f, 0.26f, 0.66f)
                lineToRelative(-4f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.4f)
                lineToRelative(4f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.26f)
                close()
                moveTo(4.33f, 5.38f)
                curveToRelative(0.2f, 0.18f, 0.23f, 0.5f, 0.04f, 0.7f)
                lineTo(2.67f, 8f)
                lineToRelative(1.7f, 1.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.74f, 0.66f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.66f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.04f)
                close()
                moveToRelative(7.34f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.04f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.66f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.74f, -0.66f)
                lineTo(13.33f, 8f)
                lineToRelative(-1.7f, -1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, -0.7f)
                close()
            }
        }.build()
        return _Code16!!
    }

@Suppress("ObjectPropertyName")
private var _Code16: ImageVector? = null
