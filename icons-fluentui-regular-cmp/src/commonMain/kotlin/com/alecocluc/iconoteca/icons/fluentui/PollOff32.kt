package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PollOff32: ImageVector
    get() {
        if (_PollOff32 != null) {
            return _PollOff32!!
        }
        _PollOff32 = ImageVector.Builder(
            name = "PollOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(27.17f, 28.58f)
                lineToRelative(1.12f, 1.13f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineTo(12f, 13.4f)
                verticalLineTo(25.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineToRelative(-5.09f)
                lineToRelative(3f, 3f)
                verticalLineToRelative(2.09f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.17f, 3.08f)
                close()
                moveTo(25.58f, 27f)
                lineTo(24f, 25.4f)
                verticalLineToRelative(0.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.58f, 1.5f)
                close()
                moveTo(17f, 18.4f)
                verticalLineToRelative(7.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(15.41f)
                lineToRelative(3f, 3f)
                close()
                moveTo(17f, 6.5f)
                verticalLineToRelative(6.97f)
                lineToRelative(2f, 2f)
                verticalLineTo(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(1.97f)
                lineToRelative(2f, 2f)
                verticalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(5f, 11.97f)
                lineToRelative(2f, 2f)
                verticalLineTo(12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(10.97f)
                lineToRelative(2f, 2f)
                verticalLineTo(12.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(5.97f)
                close()
                moveTo(5.5f, 15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 18.5f)
                verticalLineToRelative(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 7f, 0f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 15f)
                close()
                moveTo(4f, 18.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _PollOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff32: ImageVector? = null
