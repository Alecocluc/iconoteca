package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight20: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight20 != null) {
            return _ArrowFlowDiagonalUpRight20!!
        }
        _ArrowFlowDiagonalUpRight20 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-6.56f, 6.55f)
                arcToRelative(3f, 3f, 0f, true, false, 0.7f, 0.7f)
                lineTo(15f, 5.72f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(4f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight20: ImageVector? = null
