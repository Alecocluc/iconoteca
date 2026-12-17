package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TetrisApp48: ImageVector
    get() {
        if (_TetrisApp48 != null) {
            return _TetrisApp48!!
        }
        _TetrisApp48 = ImageVector.Builder(
            name = "TetrisApp48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                close()
                moveTo(6f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                close()
                moveToRelative(20f, 0f)
                horizontalLineTo(16f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-8f)
                close()
                moveTo(36f, 4f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveTo(10f, 35f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(22f, -2f)
                horizontalLineTo(22f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(10f)
                verticalLineTo(33f)
                close()
                moveToRelative(2f, 0f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-8f)
                verticalLineTo(33f)
                close()
                moveToRelative(2f, -12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _TetrisApp48!!
    }

@Suppress("ObjectPropertyName")
private var _TetrisApp48: ImageVector? = null
