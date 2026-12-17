package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMoveBelow20: ImageVector
    get() {
        if (_TableMoveBelow20 != null) {
            return _TableMoveBelow20!!
        }
        _TableMoveBelow20 = ImageVector.Builder(
            name = "TableMoveBelow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(-0.5f, -4.5f)
                horizontalLineToRelative(-3.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.62f, -0.41f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(3.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.62f, 0.41f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(16f, 7f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
                moveTo(7f, 4f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                close()
                moveToRelative(9f, 3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-7.15f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-0.65f, 0.64f)
                verticalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(-0.65f, -0.65f)
                close()
            }
        }.build()
        return _TableMoveBelow20!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveBelow20: ImageVector? = null
