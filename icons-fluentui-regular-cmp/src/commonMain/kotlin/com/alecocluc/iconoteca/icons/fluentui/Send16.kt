package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Send16: ImageVector
    get() {
        if (_Send16 != null) {
            return _Send16!!
        }
        _Send16 = ImageVector.Builder(
            name = "Send16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.18f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.07f)
                lineToRelative(13f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                lineToRelative(-13f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.6f)
                lineTo(2.98f, 8f)
                lineTo(1.02f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.53f)
                close()
                moveTo(3.87f, 8.5f)
                lineToRelative(-1.55f, 5.03f)
                lineTo(13.38f, 8f)
                lineTo(2.32f, 2.47f)
                lineTo(3.87f, 7.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3.87f)
                close()
            }
        }.build()
        return _Send16!!
    }

@Suppress("ObjectPropertyName")
private var _Send16: ImageVector? = null
