package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlashForward12: ImageVector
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
                moveTo(7.46f, 1.03f)
                curveToRelative(0.4f, 0.12f, 0.63f, 0.53f, 0.51f, 0.93f)
                lineToRelative(-2.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.44f, -0.42f)
                lineToRelative(2.5f, -8.5f)
                curveToRelative(0.12f, -0.4f, 0.54f, -0.63f, 0.93f, -0.5f)
                close()
            }
        }.build()
        return _SlashForward12!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward12: ImageVector? = null
