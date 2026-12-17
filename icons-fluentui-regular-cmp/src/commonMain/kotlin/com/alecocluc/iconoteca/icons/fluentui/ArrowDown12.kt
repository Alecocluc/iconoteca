package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDown12: ImageVector
    get() {
        if (_ArrowDown12 != null) {
            return _ArrowDown12!!
        }
        _ArrowDown12 = ImageVector.Builder(
            name = "ArrowDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.8f)
                lineToRelative(2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(5.5f, 8.79f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowDown12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown12: ImageVector? = null
