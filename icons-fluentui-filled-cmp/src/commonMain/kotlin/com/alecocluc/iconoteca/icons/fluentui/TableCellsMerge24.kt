package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsMerge24: ImageVector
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
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(0.25f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.25f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(18f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(12.58f, 3.25f)
                lineToRelative(-0.89f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, -1f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.01f, 0.99f)
                lineToRelative(-2f, 2.26f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.13f, -1f)
                lineToRelative(0.89f, -1f)
                horizontalLineTo(8.42f)
                lineToRelative(0.9f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.12f, 1f)
                lineToRelative(-0.89f, 1f)
                horizontalLineToRelative(7.16f)
                close()
                moveTo(3f, 17.75f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                close()
            }
        }.build()
        return _TableCellsMerge24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsMerge24: ImageVector? = null
