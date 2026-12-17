package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Triangle20: ImageVector
    get() {
        if (_Triangle20 != null) {
            return _Triangle20!!
        }
        _Triangle20 = ImageVector.Builder(
            name = "Triangle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.18f, 15.8f)
                curveToRelative(-0.53f, 1f, 0.2f, 2.2f, 1.32f, 2.2f)
                horizontalLineToRelative(15f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.32f, -2.22f)
                lineToRelative(-7.6f, -14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.65f, 0.02f)
                lineToRelative(-7.4f, 14f)
                close()
            }
        }.build()
        return _Triangle20!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle20: ImageVector? = null
