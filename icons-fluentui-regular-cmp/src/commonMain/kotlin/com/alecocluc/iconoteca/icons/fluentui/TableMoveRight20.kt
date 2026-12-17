package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMoveRight20: ImageVector
    get() {
        if (_TableMoveRight20 != null) {
            return _TableMoveRight20!!
        }
        _TableMoveRight20 = ImageVector.Builder(
            name = "TableMoveRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-4.5f, 0.5f)
                verticalLineToRelative(3.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.41f, 0.62f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.41f, 0.62f)
                verticalLineToRelative(3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(7f, 4f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveToRelative(-3f, 8f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                close()
                moveToRelative(3f, -9f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveToRelative(1.65f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-0.65f, 0.65f)
                close()
            }
        }.build()
        return _TableMoveRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveRight20: ImageVector? = null
