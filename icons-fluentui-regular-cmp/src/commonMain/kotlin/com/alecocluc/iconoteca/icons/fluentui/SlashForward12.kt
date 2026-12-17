package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlashForward12: ImageVector
    get() {
        if (_SlashForward12 != null) {
            return _SlashForward12!!
        }
        _SlashForward12 = ImageVector.Builder(
            name = "SlashForward12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.66f, 1.03f)
                curveToRelative(0.26f, 0.08f, 0.4f, 0.37f, 0.31f, 0.63f)
                lineToRelative(-3f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, -0.32f)
                lineToRelative(3f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.31f)
                close()
            }
        }.build()
        return _SlashForward12!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward12: ImageVector? = null
