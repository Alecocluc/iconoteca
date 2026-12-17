package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PasswordClock48: ImageVector
    get() {
        if (_PasswordClock48 != null) {
            return _PasswordClock48!!
        }
        _PasswordClock48 = ImageVector.Builder(
            name = "PasswordClock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 13.25f)
                curveTo(4f, 9.8f, 6.8f, 7f, 10.25f, 7f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 7f, 44f, 9.8f, 44f, 13.25f)
                verticalLineToRelative(11.37f)
                arcToRelative(12.96f, 12.96f, 0f, false, false, -15.5f, -1.88f)
                lineTo(26.77f, 21f)
                lineToRelative(1.86f, -1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(25f, 19.23f)
                lineToRelative(-1.87f, -1.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(23.23f, 21f)
                lineToRelative(-1.86f, 1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(25f, 22.77f)
                lineToRelative(1.44f, 1.44f)
                arcTo(12.97f, 12.97f, 0f, false, false, 22.04f, 35f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 28.75f)
                verticalLineToRelative(-15.5f)
                close()
                moveToRelative(8.13f, 4.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(12.23f, 21f)
                lineToRelative(-1.86f, 1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(14f, 22.77f)
                lineToRelative(1.87f, 1.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(15.77f, 21f)
                lineToRelative(1.86f, -1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(14f, 19.23f)
                lineToRelative(-1.87f, -1.86f)
                close()
                moveTo(46f, 34f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
        }.build()
        return _PasswordClock48!!
    }

@Suppress("ObjectPropertyName")
private var _PasswordClock48: ImageVector? = null
