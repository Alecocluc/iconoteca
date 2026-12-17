package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableCellCross24: ImageVector
    get() {
        if (_TableCellCross24 != null) {
            return _TableCellCross24!!
        }
        _TableCellCross24 = ImageVector.Builder(
            name = "TableCellCross24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.75f)
                curveTo(20.99f, 8f, 22f, 9f, 22f, 10.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(16f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-3.5f)
                curveTo(9.01f, 22f, 8f, 21f, 8f, 19.75f)
                verticalLineTo(16f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 16f, 2f, 15f, 2f, 13.75f)
                verticalLineToRelative(-3.5f)
                curveTo(2f, 9.01f, 3f, 8f, 4.25f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(4.25f)
                curveTo(8f, 3.01f, 9f, 2f, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(9.5f, 19.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(3.75f)
                close()
                moveTo(4.25f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(5.25f, 5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(6.5f, 0f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-5.75f, -11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _TableCellCross24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCellCross24: ImageVector? = null
