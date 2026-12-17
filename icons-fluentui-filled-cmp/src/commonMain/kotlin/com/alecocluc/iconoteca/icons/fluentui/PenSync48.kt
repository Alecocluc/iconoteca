package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenSync48: ImageVector
    get() {
        if (_PenSync48 != null) {
            return _PenSync48!!
        }
        _PenSync48 = ImageVector.Builder(
            name = "PenSync48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.2f, 6.03f)
                arcToRelative(6.9f, 6.9f, 0f, true, true, 9.77f, 9.76f)
                lineToRelative(-6.45f, 6.45f)
                arcToRelative(13f, 13f, 0f, false, false, -15.28f, 15.28f)
                lineToRelative(-2.43f, 2.44f)
                arcToRelative(6f, 6f, 0f, false, true, -2.76f, 1.58f)
                lineToRelative(-9.49f, 2.42f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.52f, -1.52f)
                lineToRelative(2.43f, -9.49f)
                arcToRelative(6f, 6f, 0f, false, true, 1.57f, -2.75f)
                lineTo(32.2f, 6.03f)
                close()
                moveTo(22f, 35f)
                arcToRelative(11f, 11f, 0f, true, false, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, -22f, 0f)
                close()
                moveToRelative(8.65f, -7.1f)
                arcTo(7f, 7f, 0f, false, true, 38f, 29.6f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(0.57f)
                arcToRelative(5f, 5f, 0f, false, false, -7.1f, -0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.41f)
                arcToRelative(7f, 7f, 0f, false, true, 2.6f, -1.64f)
                close()
                moveToRelative(4.7f, 14.2f)
                arcTo(7f, 7f, 0f, false, true, 28f, 40.4f)
                verticalLineToRelative(0.6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(5f, 5f, 0f, false, false, 7.1f, 0.04f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.41f)
                arcToRelative(7f, 7f, 0f, false, true, -2.6f, 1.64f)
                close()
            }
        }.build()
        return _PenSync48!!
    }

@Suppress("ObjectPropertyName")
private var _PenSync48: ImageVector? = null
