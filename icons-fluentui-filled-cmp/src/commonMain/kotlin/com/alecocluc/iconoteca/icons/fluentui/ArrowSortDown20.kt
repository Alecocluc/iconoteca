package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortDown20: ImageVector
    get() {
        if (_ArrowSortDown20 != null) {
            return _ArrowSortDown20!!
        }
        _ArrowSortDown20 = ImageVector.Builder(
            name = "ArrowSortDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 17f)
                curveToRelative(0.23f, 0f, 0.45f, -0.1f, 0.59f, -0.28f)
                lineToRelative(2.94f, -2.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-1.72f, 1.71f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(10.7f)
                lineTo(7.28f, 12.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(3f, 3.01f)
                curveToRelative(0.15f, 0.15f, 0.34f, 0.22f, 0.53f, 0.22f)
                close()
            }
        }.build()
        return _ArrowSortDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortDown20: ImageVector? = null
