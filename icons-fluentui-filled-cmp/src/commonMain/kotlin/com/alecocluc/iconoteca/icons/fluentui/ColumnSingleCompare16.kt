package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ColumnSingleCompare16: ImageVector
    get() {
        if (_ColumnSingleCompare16 != null) {
            return _ColumnSingleCompare16!!
        }
        _ColumnSingleCompare16 = ImageVector.Builder(
            name = "ColumnSingleCompare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 1f)
                curveTo(3.78f, 1f, 3f, 1.78f, 3f, 2.75f)
                verticalLineToRelative(10.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 4.75f, 15f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(2.75f)
                curveTo(13f, 1.78f, 12.22f, 1f, 11.25f, 1f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(4f, 5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _ColumnSingleCompare16!!
    }

@Suppress("ObjectPropertyName")
private var _ColumnSingleCompare16: ImageVector? = null
