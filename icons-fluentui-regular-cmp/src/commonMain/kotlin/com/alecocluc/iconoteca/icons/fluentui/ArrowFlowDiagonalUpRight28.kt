package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowFlowDiagonalUpRight28: ImageVector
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
                moveTo(23.25f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6.56f)
                lineTo(12.02f, 17.04f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -1.02f, -1.1f)
                lineTo(21.44f, 5.5f)
                horizontalLineToRelative(-6.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(-15f, 8.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
        }.build()
        return _ArrowFlowDiagonalUpRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFlowDiagonalUpRight28: ImageVector? = null
