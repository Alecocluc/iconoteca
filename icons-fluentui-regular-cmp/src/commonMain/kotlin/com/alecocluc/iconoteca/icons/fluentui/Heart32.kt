package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Heart32: ImageVector
    get() {
        if (_Heart32 != null) {
            return _Heart32!!
        }
        _Heart32 = ImageVector.Builder(
            name = "Heart32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.38f, 7.13f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, 12.15f, 0f)
                lineToRelative(0.46f, 0.64f)
                lineToRelative(0.42f, -0.6f)
                arcTo(7.48f, 7.48f, 0f, true, true, 28f, 16.59f)
                lineToRelative(-11.27f, 12.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.46f, 0f)
                lineTo(3.99f, 16.54f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -0.6f, -9.4f)
                close()
                moveTo(13.9f, 8.3f)
                arcToRelative(5.46f, 5.46f, 0f, true, false, -8.44f, 6.89f)
                lineTo(16f, 26.53f)
                lineToRelative(10.54f, -11.31f)
                arcToRelative(5.48f, 5.48f, 0f, true, false, -8.5f, -6.89f)
                lineToRelative(-1.22f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1.63f, 0f)
                lineToRelative(-1.29f, -1.8f)
                close()
            }
        }.build()
        return _Heart32!!
    }

@Suppress("ObjectPropertyName")
private var _Heart32: ImageVector? = null
