package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortUp20: ImageVector
    get() {
        if (_ArrowSortUp20 != null) {
            return _ArrowSortUp20!!
        }
        _ArrowSortUp20 = ImageVector.Builder(
            name = "ArrowSortUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 3f)
                curveToRelative(0.23f, 0f, 0.45f, 0.1f, 0.59f, 0.28f)
                lineToRelative(2.94f, 2.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(10.5f, 5.57f)
                verticalLineToRelative(10.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.55f)
                lineTo(7.28f, 7.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3f, -3.01f)
                arcTo(0.73f, 0.73f, 0f, false, true, 9.75f, 3f)
                close()
            }
        }.build()
        return _ArrowSortUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUp20: ImageVector? = null
