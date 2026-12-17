package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Send32: ImageVector
    get() {
        if (_Send32 != null) {
            return _Send32!!
        }
        _Send32 = ImageVector.Builder(
            name = "Send32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.18f, 2.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 1.8f)
                lineToRelative(2.85f, 8.89f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, 0.68f)
                lineToRelative(11.86f, 1.98f)
                curveToRelative(0.56f, 0.09f, 0.56f, 0.89f, 0f, 0.98f)
                lineTo(5.72f, 18.47f)
                arcToRelative(1f, 1f, 0f, false, false, -0.78f, 0.68f)
                lineToRelative(-2.86f, 8.89f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.8f)
                lineToRelative(24.99f, -12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.68f)
                lineToRelative(-25f, -12.5f)
                close()
            }
        }.build()
        return _Send32!!
    }

@Suppress("ObjectPropertyName")
private var _Send32: ImageVector? = null
