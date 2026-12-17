package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MathSymbols48: ImageVector
    get() {
        if (_MathSymbols48 != null) {
            return _MathSymbols48!!
        }
        _MathSymbols48 = ImageVector.Builder(
            name = "MathSymbols48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 4f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(6.25f)
                horizontalLineToRelative(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(6.25f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(15.5f, 7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-14.5f)
                close()
                moveTo(27f, 35.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-14.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(35.5f, 32f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(2f, 8.75f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(4.37f, 29.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(6.37f, 6.36f)
                lineToRelative(6.37f, -6.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-6.36f, 6.37f)
                lineToRelative(6.36f, 6.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-6.37f, -6.36f)
                lineToRelative(-6.37f, 6.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(6.36f, -6.37f)
                lineToRelative(-6.36f, -6.37f)
                close()
            }
        }.build()
        return _MathSymbols48!!
    }

@Suppress("ObjectPropertyName")
private var _MathSymbols48: ImageVector? = null
