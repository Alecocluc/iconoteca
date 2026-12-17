package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineFlowDiagonalUpRight16: ImageVector
    get() {
        if (_LineFlowDiagonalUpRight16 != null) {
            return _LineFlowDiagonalUpRight16!!
        }
        _LineFlowDiagonalUpRight16 = ImageVector.Builder(
            name = "LineFlowDiagonalUpRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.85f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(5.88f, 9.4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(6.27f, -6.26f)
                close()
                moveTo(3f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _LineFlowDiagonalUpRight16!!
    }

@Suppress("ObjectPropertyName")
private var _LineFlowDiagonalUpRight16: ImageVector? = null
