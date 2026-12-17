package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortDown16: ImageVector
    get() {
        if (_ArrowSortDown16 != null) {
            return _ArrowSortDown16!!
        }
        _ArrowSortDown16 = ImageVector.Builder(
            name = "ArrowSortDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.22f, 13.78f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2.75f, -2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(8.5f, 11.44f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.69f)
                lineTo(5.53f, 9.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.75f, 2.75f)
                close()
            }
        }.build()
        return _ArrowSortDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortDown16: ImageVector? = null
