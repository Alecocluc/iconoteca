package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUp20: ImageVector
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
                moveTo(3.2f, 8.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, 1.04f)
                lineToRelative(4.95f, -5.24f)
                verticalLineToRelative(12.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.52f)
                lineToRelative(4.95f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, -1.04f)
                lineToRelative(-6.08f, -6.41f)
                arcToRelative(1f, 1f, 0f, false, false, -1.45f, 0f)
                lineTo(3.2f, 8.73f)
                close()
            }
        }.build()
        return _ArrowUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp20: ImageVector? = null
