package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlashForward20: ImageVector
    get() {
        if (_SlashForward20 != null) {
            return _SlashForward20!!
        }
        _SlashForward20 = ImageVector.Builder(
            name = "SlashForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.66f, 2.03f)
                curveToRelative(0.26f, 0.08f, 0.4f, 0.37f, 0.31f, 0.63f)
                lineToRelative(-5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, -0.32f)
                lineToRelative(5f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.31f)
                close()
            }
        }.build()
        return _SlashForward20!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward20: ImageVector? = null
