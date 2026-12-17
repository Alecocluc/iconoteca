package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PollOff24: ImageVector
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
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-0.32f, -0.32f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -4.4f, -2.2f)
                verticalLineToRelative(-2.2f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineToRelative(3.69f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -5.5f, 0f)
                verticalLineToRelative(-9.19f)
                close()
                moveToRelative(4f, 4f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineToRelative(7.69f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineToRelative(-5.19f)
                close()
                moveToRelative(4.5f, 4.5f)
                verticalLineToRelative(0.69f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.81f, 1.12f)
                lineToRelative(-1.81f, -1.8f)
                close()
                moveTo(13f, 4.76f)
                verticalLineToRelative(5.06f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                verticalLineToRelative(1.07f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(4.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(3f, 8.06f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(9.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(7.07f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(9.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -5.5f, 0f)
                verticalLineToRelative(3.07f)
                close()
                moveTo(4.75f, 12f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -5.5f, 0f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 12f)
                close()
                moveToRelative(0f, 1.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _PollOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PollOff24: ImageVector? = null
