package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight16: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight16 != null) {
            return _ArrowFlowDiagonalUpRight16!!
        }
        _ArrowFlowDiagonalUpRight16 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineTo(5.87f, 9.41f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(12f, 4.72f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(3f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight16: ImageVector? = null
