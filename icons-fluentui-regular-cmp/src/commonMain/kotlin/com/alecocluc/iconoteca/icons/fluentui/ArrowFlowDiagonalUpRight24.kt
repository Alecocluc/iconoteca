package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight24: ImageVector
    get() {
        if (_ArrowFlowDiagonalUpRight24 != null) {
            return _ArrowFlowDiagonalUpRight24!!
        }
        _ArrowFlowDiagonalUpRight24 = ImageVector.Builder(
            name = "ArrowFlowDiagonalUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.69f)
                lineToRelative(-8.2f, 8.2f)
                arcToRelative(4f, 4f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(8.2f, -8.2f)
                verticalLineToRelative(4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(4.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight24: ImageVector? = null
