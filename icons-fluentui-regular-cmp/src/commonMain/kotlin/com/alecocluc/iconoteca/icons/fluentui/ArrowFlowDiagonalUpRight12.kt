package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight12: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight12 != null) {
            return _ArrowFlowDiagonalUpRight12!!
        }
        _ArrowFlowDiagonalUpRight12 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineTo(4.87f, 6.41f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(10f, 2.72f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(2f, 8.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight12: ImageVector? = null
