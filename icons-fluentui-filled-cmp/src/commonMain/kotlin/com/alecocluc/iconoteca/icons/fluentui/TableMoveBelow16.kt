package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveBelow16: ImageVector
    get() {
        if (_TableMoveBelow16 != null) {
            return _TableMoveBelow16!!
        }
        _TableMoveBelow16 = ImageVector.Builder(
            name = "TableMoveBelow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                close()
                moveTo(5f, 10f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(9f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3.5f)
                close()
                moveTo(10f, 6f)
                verticalLineToRelative(2.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.5f, -0.09f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                curveToRelative(-0.17f, 0f, -0.34f, 0.03f, -0.5f, 0.09f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                close()
                moveTo(6f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveTo(4.5f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
                moveToRelative(1.65f, 7.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(0.65f, 0.64f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1.8f)
                lineToRelative(0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _TableMoveBelow16!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveBelow16: ImageVector? = null
