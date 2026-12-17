package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowDiagonalUpRight12: ImageVector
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
                moveTo(6f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(2.7f)
                lineTo(5.59f, 7.13f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(9.28f, 2f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight12: ImageVector? = null
