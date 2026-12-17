package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTurnLeftDown20: ImageVector
    get() {
        if (_ArrowTurnLeftDown20 != null) {
            return _ArrowTurnLeftDown20!!
        }
        _ArrowTurnLeftDown20 = ImageVector.Builder(
            name = "ArrowTurnLeftDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.15f, 11.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(4f, 4f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8f, 14.29f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6.3f)
                lineToRelative(-3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowTurnLeftDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftDown20: ImageVector? = null
