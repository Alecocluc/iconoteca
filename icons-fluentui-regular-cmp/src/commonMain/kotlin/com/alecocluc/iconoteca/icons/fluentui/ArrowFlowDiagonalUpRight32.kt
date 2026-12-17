package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight32: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight32 != null) {
            return _ArrowFlowDiagonalUpRight32!!
        }
        _ArrowFlowDiagonalUpRight32 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.59f)
                lineTo(11.62f, 18.97f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 1.41f, 1.41f)
                lineTo(25f, 8.41f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(5f, 23.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight32: ImageVector? = null
