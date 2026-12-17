package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSortUp24: ImageVector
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
                moveToRelative(6.72f, 8.71f)
                lineToRelative(4.5f, -4.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.97f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.22f, -3.22f)
                verticalLineToRelative(12.7f)
                curveToRelative(0f, 0.37f, -0.28f, 0.69f, -0.65f, 0.74f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.64f)
                verticalLineTo(6.56f)
                lineTo(7.78f, 9.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.09f)
                lineToRelative(4.5f, -4.49f)
                lineToRelative(-4.5f, 4.5f)
                close()
            }
        }.build()
        return _ArrowSortUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUp24: ImageVector? = null
