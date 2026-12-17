package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUp24: ImageVector
    get() {
        if (_ArrowUp24 != null) {
            return _ArrowUp24!!
        }
        _ArrowUp24 = ImageVector.Builder(
            name = "ArrowUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.28f, 10.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.43f, 1.4f)
                lineTo(11f, 6.33f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6.33f)
                lineToRelative(5.28f, 5.37f)
                arcToRelative(1f, 1f, 0f, false, false, 1.43f, -1.4f)
                lineToRelative(-6.82f, -6.93f)
                curveToRelative(-0.5f, -0.5f, -1.3f, -0.5f, -1.78f, 0f)
                lineTo(4.28f, 10.3f)
                close()
            }
        }.build()
        return _ArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp24: ImageVector? = null
