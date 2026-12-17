package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineFlowDiagonalUpRight24: ImageVector
    get() {
        if (_LineFlowDiagonalUpRight24 != null) {
            return _LineFlowDiagonalUpRight24!!
        }
        _LineFlowDiagonalUpRight24 = ImageVector.Builder(
            name = "LineFlowDiagonalUpRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.78f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-9.47f, 9.47f)
                arcToRelative(4f, 4f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(9.47f, -9.47f)
                close()
                moveTo(4.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _LineFlowDiagonalUpRight24!!
    }

@Suppress("ObjectPropertyName")
private var _LineFlowDiagonalUpRight24: ImageVector? = null
