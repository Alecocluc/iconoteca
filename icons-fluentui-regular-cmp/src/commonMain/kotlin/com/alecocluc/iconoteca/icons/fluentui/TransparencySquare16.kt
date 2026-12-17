package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TransparencySquare16: ImageVector
    get() {
        if (_TransparencySquare16 != null) {
            return _TransparencySquare16!!
        }
        _TransparencySquare16 = ImageVector.Builder(
            name = "TransparencySquare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-7f, 1f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(13f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(8f)
                horizontalLineTo(13f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(5.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(8f, 10.5f)
                horizontalLineTo(5.5f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(10.5f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _TransparencySquare16!!
    }

@Suppress("ObjectPropertyName")
private var _TransparencySquare16: ImageVector? = null
