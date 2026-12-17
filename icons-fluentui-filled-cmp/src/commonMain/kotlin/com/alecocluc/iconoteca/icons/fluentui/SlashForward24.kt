package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlashForward24: ImageVector
    get() {
        if (_SlashForward24 != null) {
            return _SlashForward24!!
        }
        _SlashForward24 = ImageVector.Builder(
            name = "SlashForward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.32f, 2.05f)
                arcToRelative(1f, 1f, 0f, false, true, 0.63f, 1.27f)
                lineToRelative(-6f, 18f)
                arcToRelative(1f, 1f, 0f, true, true, -1.9f, -0.64f)
                lineToRelative(6f, -18f)
                arcToRelative(1f, 1f, 0f, false, true, 1.27f, -0.63f)
                close()
            }
        }.build()
        return _SlashForward24!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward24: ImageVector? = null
