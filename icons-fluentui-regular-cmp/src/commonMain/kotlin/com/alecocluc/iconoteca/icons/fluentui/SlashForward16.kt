package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlashForward16: ImageVector
    get() {
        if (_SlashForward16 != null) {
            return _SlashForward16!!
        }
        _SlashForward16 = ImageVector.Builder(
            name = "SlashForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.44f, 2.04f)
                curveToRelative(0.26f, 0.1f, 0.38f, 0.4f, 0.27f, 0.65f)
                lineToRelative(-4.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.38f)
                lineToRelative(4.5f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.27f)
                close()
            }
        }.build()
        return _SlashForward16!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward16: ImageVector? = null
