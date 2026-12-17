package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveLeft20: ImageVector
    get() {
        if (_TableMoveLeft20 != null) {
            return _TableMoveLeft20!!
        }
        _TableMoveLeft20 = ImageVector.Builder(
            name = "TableMoveLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(9f, -4.5f)
                horizontalLineTo(8.41f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.33f, 0.09f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, -0.17f, -0.03f, -0.34f, -0.09f, -0.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5f, -7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-5f, -2f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(5f, 9f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-9f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(9f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7.35f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.7f)
                lineToRelative(0.65f, -0.65f)
                close()
            }
        }.build()
        return _TableMoveLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveLeft20: ImageVector? = null
