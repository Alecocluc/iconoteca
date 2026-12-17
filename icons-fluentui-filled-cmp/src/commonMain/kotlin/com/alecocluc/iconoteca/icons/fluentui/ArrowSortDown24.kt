package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortDown24: ImageVector
    get() {
        if (_ArrowSortDown24 != null) {
            return _ArrowSortDown24!!
        }
        _ArrowSortDown24 = ImageVector.Builder(
            name = "ArrowSortDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.88f, 4.01f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineToRelative(11.7f)
                lineToRelative(2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.31f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -1.5f)
                lineToRelative(0.1f, 0.08f)
                lineTo(11f, 16.6f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -0.99f)
                horizontalLineTo(12f)
                horizontalLineToRelative(-0.12f)
                close()
            }
        }.build()
        return _ArrowSortDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortDown24: ImageVector? = null
