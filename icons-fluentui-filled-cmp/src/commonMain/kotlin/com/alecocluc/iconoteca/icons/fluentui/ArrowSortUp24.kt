package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortUp24: ImageVector
    get() {
        if (_ArrowSortUp24 != null) {
            return _ArrowSortUp24!!
        }
        _ArrowSortUp24 = ImageVector.Builder(
            name = "ArrowSortUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.3f, 8.3f)
                lineToRelative(3.99f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.1f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.5f)
                lineToRelative(-0.1f, -0.1f)
                lineTo(13f, 7.43f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(7.4f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.31f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.32f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, 4f)
                close()
            }
        }.build()
        return _ArrowSortUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUp24: ImageVector? = null
