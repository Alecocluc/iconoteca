package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineFlowDiagonalUpRight20: ImageVector
    get() {
        if (_LineFlowDiagonalUpRight20 != null) {
            return _LineFlowDiagonalUpRight20!!
        }
        _LineFlowDiagonalUpRight20 = ImageVector.Builder(
            name = "LineFlowDiagonalUpRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-7.41f, 7.4f)
                arcToRelative(3f, 3f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(7.41f, -7.4f)
                close()
                moveTo(4f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _LineFlowDiagonalUpRight20!!
    }

@Suppress("ObjectPropertyName")
private var _LineFlowDiagonalUpRight20: ImageVector? = null
