package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Triangle20: ImageVector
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
                moveTo(2.5f, 18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.32f, -2.2f)
                lineToRelative(7.4f, -14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.64f, -0.02f)
                lineToRelative(7.6f, 14f)
                arcTo(1.5f, 1.5f, 0f, false, true, 17.5f, 18f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(-0.44f, -1.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.73f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, -0.74f)
                lineToRelative(-7.6f, -14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.89f, 0f)
                lineToRelative(-7.39f, 14f)
                close()
            }
        }.build()
        return _Triangle20!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle20: ImageVector? = null
