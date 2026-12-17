package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUp28: ImageVector
    get() {
        if (_ArrowUp28 != null) {
            return _ArrowUp28!!
        }
        _ArrowUp28 = ImageVector.Builder(
            name = "ArrowUp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3f, 12.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, 1.4f)
                lineToRelative(7.3f, -7.37f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6.33f)
                lineToRelative(7.28f, 7.37f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineTo(14.9f, 3.37f)
                curveToRelative(-0.49f, -0.5f, -1.29f, -0.5f, -1.78f, 0f)
                lineTo(4.3f, 12.3f)
                close()
            }
        }.build()
        return _ArrowUp28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp28: ImageVector? = null
