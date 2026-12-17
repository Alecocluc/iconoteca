package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortUp16: ImageVector
    get() {
        if (_ArrowSortUp16 != null) {
            return _ArrowSortUp16!!
        }
        _ArrowSortUp16 = ImageVector.Builder(
            name = "ArrowSortUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2.75f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(8.5f, 4.56f)
                verticalLineToRelative(8.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.56f)
                lineTo(5.53f, 6.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.75f, -2.75f)
                close()
            }
        }.build()
        return _ArrowSortUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUp16: ImageVector? = null
