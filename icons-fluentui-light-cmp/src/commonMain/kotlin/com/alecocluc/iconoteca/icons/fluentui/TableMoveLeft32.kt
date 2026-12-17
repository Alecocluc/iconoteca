package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableMoveLeft32: ImageVector
    get() {
        if (_TableMoveLeft32 != null) {
            return _TableMoveLeft32!!
        }
        _TableMoveLeft32 = ImageVector.Builder(
            name = "TableMoveLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 28.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(25f)
                close()
                moveToRelative(3.15f, -12.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(7.71f, 15.5f)
                horizontalLineToRelative(6.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(11f, 28.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(9f, -7.5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(1f, 7f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(21f)
                close()
                moveToRelative(7f, -17f)
                horizontalLineToRelative(-7f)
                verticalLineTo(4f)
                horizontalLineToRelative(3.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 28f, 7.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(-8f, -7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(8f, 16f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _TableMoveLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveLeft32: ImageVector? = null
