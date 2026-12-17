package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveBelow20: ImageVector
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
                moveTo(16.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                close()
                moveTo(12f, 8f)
                verticalLineToRelative(3.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.5f, -0.09f)
                verticalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(1f)
                curveToRelative(-0.17f, 0f, -0.34f, 0.03f, -0.5f, 0.09f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                close()
                moveTo(5f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(3f, 8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(8f)
                close()
                moveToRelative(9f, -5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 9f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(13f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                close()
                moveToRelative(-4.15f, 9.65f)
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
