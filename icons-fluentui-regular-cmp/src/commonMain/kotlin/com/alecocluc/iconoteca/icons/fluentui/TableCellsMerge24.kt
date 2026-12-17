package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellsMerge24: ImageVector
    get() {
        if (_TableCellsMerge24 != null) {
            return _TableCellsMerge24!!
        }
        _TableCellsMerge24 = ImageVector.Builder(
            name = "TableCellsMerge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.58f, 11.25f)
                horizontalLineTo(8.42f)
                lineToRelative(0.9f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, -1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, -1f)
                lineToRelative(-0.89f, -1f)
                horizontalLineToRelative(7.16f)
                lineToRelative(-0.89f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.12f, 1f)
                lineToRelative(2f, -2.25f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.01f, -1f)
                lineToRelative(-2f, -2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.12f, 1f)
                lineToRelative(0.89f, 1f)
                close()
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-0.25f)
                close()
                moveTo(4.5f, 8f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-15f)
                verticalLineTo(8f)
                close()
                moveToRelative(15f, 9.5f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(15f)
                close()
            }
        }.build()
        return _TableCellsMerge24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsMerge24: ImageVector? = null
