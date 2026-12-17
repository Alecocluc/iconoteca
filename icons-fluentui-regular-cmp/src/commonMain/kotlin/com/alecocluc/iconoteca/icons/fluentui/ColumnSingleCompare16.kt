package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColumnSingleCompare16: ImageVector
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
                moveTo(3f, 2.75f)
                curveTo(3f, 1.78f, 3.78f, 1f, 4.75f, 1f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6.5f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineTo(2.75f)
                close()
                moveTo(4.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(8f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(4f, 9f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 2f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _ColumnSingleCompare16!!
    }

@Suppress("ObjectPropertyName")
private var _ColumnSingleCompare16: ImageVector? = null
