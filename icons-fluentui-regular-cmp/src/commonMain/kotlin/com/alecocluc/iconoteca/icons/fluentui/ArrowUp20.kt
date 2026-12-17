package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUp20: ImageVector
    get() {
        if (_ArrowUp20 != null) {
            return _ArrowUp20!!
        }
        _ArrowUp20 = ImageVector.Builder(
            name = "ArrowUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.13f, 9.16f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.74f, 0.68f)
                lineTo(9.5f, 3.67f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(3.67f)
                lineToRelative(5.63f, 6.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, -0.68f)
                lineToRelative(-6.32f, -6.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, 0f)
                lineTo(3.13f, 9.16f)
                close()
            }
        }.build()
        return _ArrowUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp20: ImageVector? = null
