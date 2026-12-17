package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCellsMerge20: ImageVector
    get() {
        if (_TableCellsMerge20 != null) {
            return _TableCellsMerge20!!
        }
        _TableCellsMerge20 = ImageVector.Builder(
            name = "TableCellsMerge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(14f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                close()
                moveToRelative(4.35f, 1.85f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineToRelative(6.58f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                horizontalLineTo(6.71f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveTo(3f, 14f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
            }
        }.build()
        return _TableCellsMerge20!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellsMerge20: ImageVector? = null
