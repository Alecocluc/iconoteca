package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PasswordClock48: ImageVector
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
                moveTo(10.25f, 7f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 13.25f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 32.2f, 6.8f, 35f, 10.25f, 35f)
                horizontalLineToRelative(11.79f)
                arcToRelative(13.18f, 13.18f, 0f, false, true, 0.05f, -2.5f)
                horizontalLineTo(10.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(9.49f)
                curveToRelative(0.9f, 0.52f, 1.75f, 1.16f, 2.5f, 1.88f)
                verticalLineTo(13.25f)
                curveTo(44f, 9.8f, 41.2f, 7f, 37.75f, 7f)
                horizontalLineToRelative(-27.5f)
                close()
                moveToRelative(16.2f, 17.21f)
                curveToRelative(0.63f, -0.55f, 1.32f, -1.05f, 2.05f, -1.47f)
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
                close()
                moveToRelative(-14.32f, -6.84f)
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
