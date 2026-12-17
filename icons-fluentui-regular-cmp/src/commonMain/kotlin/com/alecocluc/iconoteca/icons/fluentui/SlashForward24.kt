package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlashForward24: ImageVector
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
                moveTo(15.5f, 2.04f)
                curveToRelative(0.39f, 0.14f, 0.6f, 0.57f, 0.46f, 0.96f)
                lineToRelative(-6.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.42f, -0.5f)
                lineToRelative(6.5f, -18.5f)
                curveToRelative(0.14f, -0.39f, 0.57f, -0.6f, 0.96f, -0.46f)
                close()
            }
        }.build()
        return _SlashForward24!!
    }

@Suppress("ObjectPropertyName")
private var _SlashForward24: ImageVector? = null
