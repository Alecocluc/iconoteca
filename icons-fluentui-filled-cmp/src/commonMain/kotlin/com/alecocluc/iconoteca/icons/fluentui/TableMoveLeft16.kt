package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveLeft16: ImageVector
    get() {
        if (_TableMoveLeft16 != null) {
            return _TableMoveLeft16!!
        }
        _TableMoveLeft16 = ImageVector.Builder(
            name = "TableMoveLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(11f)
                close()
                moveTo(6f, 5f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(3.5f, -4f)
                horizontalLineTo(7.41f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.33f, 0.09f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                curveToRelative(0f, -0.17f, -0.03f, -0.34f, -0.09f, -0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(3f, -5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, -1.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(2f)
                horizontalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                close()
                moveTo(6.35f, 6.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.7f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TableMoveLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveLeft16: ImageVector? = null
