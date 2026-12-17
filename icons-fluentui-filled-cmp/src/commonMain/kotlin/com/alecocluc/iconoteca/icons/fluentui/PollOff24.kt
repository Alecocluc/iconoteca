package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PollOff24: ImageVector
    get() {
        if (_PollOff24 != null) {
            return _PollOff24!!
        }
        _PollOff24 = ImageVector.Builder(
            name = "PollOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 10.06f)
                verticalLineToRelative(9.19f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 5.5f, 0f)
                verticalLineToRelative(-3.69f)
                lineToRelative(1.5f, 1.5f)
                verticalLineToRelative(2.19f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 4.4f, 2.2f)
                lineToRelative(0.32f, 0.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(9f, 10.06f)
                close()
                moveToRelative(7f, 2.76f)
                lineToRelative(5.5f, 5.5f)
                verticalLineTo(9.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                verticalLineToRelative(3.07f)
                close()
                moveToRelative(-7f, -7f)
                lineToRelative(5.5f, 5.5f)
                verticalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                verticalLineToRelative(1.07f)
                close()
                moveTo(4.75f, 12f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -5.5f, 0f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 12f)
                close()
            }
        }.build()
        return _PollOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff24: ImageVector? = null
