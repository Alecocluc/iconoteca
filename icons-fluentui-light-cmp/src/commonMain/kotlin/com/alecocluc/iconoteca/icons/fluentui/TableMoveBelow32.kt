package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableMoveBelow32: ImageVector
    get() {
        if (_TableMoveBelow32 != null) {
            return _TableMoveBelow32!!
        }
        _TableMoveBelow32 = ImageVector.Builder(
            name = "TableMoveBelow32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-25f)
                close()
                moveToRelative(12.15f, -3.15f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.15f, 2.14f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                close()
                moveTo(3.5f, 21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(7.5f, -9f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(-7f, -1f)
                horizontalLineToRelative(7f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(17f, -7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(7f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineTo(21f)
                close()
                moveToRelative(7f, 8f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-8f)
                close()
                moveTo(12f, 4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _TableMoveBelow32!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveBelow32: ImageVector? = null
