package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TransparencySquare20: ImageVector
    get() {
        if (_TransparencySquare20 != null) {
            return _TransparencySquare20!!
        }
        _TransparencySquare20 = ImageVector.Builder(
            name = "TransparencySquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2.5f, 6f)
                verticalLineToRelative(8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 17.5f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14f, 2.5f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(6f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _TransparencySquare20!!
    }

@Suppress("ObjectPropertyName")
private var _TransparencySquare20: ImageVector? = null
