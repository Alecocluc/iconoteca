package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FastForward16: ImageVector
    get() {
        if (_FastForward16 != null) {
            return _FastForward16!!
        }
        _FastForward16 = ImageVector.Builder(
            name = "FastForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.46f)
                arcToRelative(1f, 1f, 0f, false, true, 1.58f, -0.81f)
                lineToRelative(5f, 3.53f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.64f)
                lineToRelative(-5f, 3.53f)
                arcTo(1f, 1f, 0f, false, true, 8f, 11.54f)
                verticalLineToRelative(-2.3f)
                lineToRelative(-4.42f, 3.11f)
                arcTo(1f, 1f, 0f, false, true, 2f, 11.54f)
                verticalLineTo(4.46f)
                arcToRelative(1f, 1f, 0f, false, true, 1.58f, -0.81f)
                lineTo(8f, 6.77f)
                verticalLineToRelative(-2.3f)
                close()
            }
        }.build()
        return _FastForward16!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward16: ImageVector? = null
