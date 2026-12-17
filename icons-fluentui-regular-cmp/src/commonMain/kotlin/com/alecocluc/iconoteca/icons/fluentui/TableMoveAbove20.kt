package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMoveAbove20: ImageVector
    get() {
        if (_TableMoveAbove20 != null) {
            return _TableMoveAbove20!!
        }
        _TableMoveAbove20 = ImageVector.Builder(
            name = "TableMoveAbove20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(3.5f, 8f)
                horizontalLineToRelative(3.88f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, 0.62f, 0.41f)
                verticalLineTo(12f)
                horizontalLineToRelative(4f)
                verticalLineTo(8.41f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.62f, -0.41f)
                horizontalLineToRelative(3.88f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 5f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(8f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
                moveTo(4f, 9f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                close()
                moveToRelative(7.15f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(0.65f, -0.64f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6.7f)
                lineToRelative(0.65f, 0.65f)
                close()
            }
        }.build()
        return _TableMoveAbove20!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveAbove20: ImageVector? = null
