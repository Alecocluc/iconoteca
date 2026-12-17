package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellCross16: ImageVector
    get() {
        if (_TableCellCross16 != null) {
            return _TableCellCross16!!
        }
        _TableCellCross16 = ImageVector.Builder(
            name = "TableCellCross16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 1f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-2.5f)
                curveTo(5.78f, 15f, 5f, 14.22f, 5f, 13.25f)
                verticalLineTo(11f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 11f, 1f, 10.22f, 1f, 9.25f)
                verticalLineToRelative(-2.5f)
                curveTo(1f, 5.78f, 1.78f, 5f, 2.75f, 5f)
                horizontalLineTo(5f)
                verticalLineTo(2.75f)
                curveTo(5f, 1.78f, 5.78f, 1f, 6.75f, 1f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(6f, 13.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.25f)
                close()
                moveTo(2.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                horizontalLineTo(2.75f)
                close()
                moveTo(6f, 10f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                close()
                moveTo(6.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.25f, 2f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TableCellCross16!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellCross16: ImageVector? = null
