package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlashForward20: ImageVector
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
                moveTo(13.02f, 2.05f)
                curveToRelative(0.38f, 0.15f, 0.58f, 0.58f, 0.43f, 0.97f)
                lineToRelative(-5.5f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.4f, -0.54f)
                lineToRelative(5.5f, -14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.43f)
                close()
            }
        }.build()
        return _SlashForward20!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward20: ImageVector? = null
