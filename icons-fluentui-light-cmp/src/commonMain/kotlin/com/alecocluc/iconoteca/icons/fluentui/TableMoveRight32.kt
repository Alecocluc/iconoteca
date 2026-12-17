package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableMoveRight32: ImageVector
    get() {
        if (_TableMoveRight32 != null) {
            return _TableMoveRight32!!
        }
        _TableMoveRight32 = ImageVector.Builder(
            name = "TableMoveRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-25f)
                close()
                moveToRelative(-3.15f, 12.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2.14f, -2.15f)
                horizontalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(6.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(3f, 3f)
                close()
                moveTo(21f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-8f)
                close()
                moveTo(12f, 11f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(-1f, -7f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineTo(11f)
                close()
                moveTo(4f, 21f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 24.5f)
                verticalLineTo(21f)
                close()
                moveToRelative(8f, 7f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(4f, 12f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _TableMoveRight32!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveRight32: ImageVector? = null
