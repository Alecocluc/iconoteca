package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlashForward16: ImageVector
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
                moveTo(10.27f, 2.05f)
                curveToRelative(0.38f, 0.15f, 0.58f, 0.58f, 0.43f, 0.97f)
                lineToRelative(-4f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.54f)
                lineToRelative(4f, -10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.43f)
                close()
            }
        }.build()
        return _SlashForward16!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward16: ImageVector? = null
