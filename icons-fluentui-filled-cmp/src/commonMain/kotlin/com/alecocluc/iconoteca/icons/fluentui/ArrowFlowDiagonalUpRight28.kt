package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFlowDiagonalUpRight28: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight28 != null) {
            return _ArrowFlowDiagonalUpRight28!!
        }
        _ArrowFlowDiagonalUpRight28 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.5f, 13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.69f)
                lineTo(11f, 15.94f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 1.02f, 1.1f)
                lineTo(22.5f, 6.56f)
                verticalLineToRelative(6.69f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight28: ImageVector? = null
