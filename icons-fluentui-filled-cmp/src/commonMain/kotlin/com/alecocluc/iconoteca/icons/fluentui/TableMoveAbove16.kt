package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveAbove16: ImageVector
    get() {
        if (_TableMoveAbove16 != null) {
            return _TableMoveAbove16!!
        }
        _TableMoveAbove16 = ImageVector.Builder(
            name = "TableMoveAbove16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(11f, 6f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6f)
                close()
                moveToRelative(-9f, 0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineTo(6.5f)
                close()
                moveTo(6f, 10f)
                verticalLineTo(7.41f)
                curveToRelative(0.16f, 0.06f, 0.33f, 0.09f, 0.5f, 0.09f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                curveToRelative(0.17f, 0f, 0.34f, -0.03f, 0.5f, -0.09f)
                verticalLineTo(10f)
                horizontalLineTo(6f)
                close()
                moveToRelative(-1f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(5f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1.5f, 0f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveTo(9.85f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-0.65f, -0.64f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5.7f)
                lineToRelative(-0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
            }
        }.build()
        return _TableMoveAbove16!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveAbove16: ImageVector? = null
