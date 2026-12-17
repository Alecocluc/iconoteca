package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendClock20: ImageVector
    get() {
        if (_SendClock20 != null) {
            return _SendClock20!!
        }
        _SendClock20 = ImageVector.Builder(
            name = "SendClock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.18f, 1.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.06f)
                lineToRelative(15f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.44f, 0.9f)
                lineToRelative(-14.01f, -7f)
                lineTo(4.88f, 8.5f)
                horizontalLineToRelative(6.62f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4.88f)
                lineToRelative(-1.61f, 6.06f)
                lineToRelative(6.1f, -3.06f)
                curveToRelative(-0.15f, 0.41f, -0.27f, 0.84f, -0.32f, 1.29f)
                lineToRelative(-6.33f, 3.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.58f)
                lineTo(3.98f, 9f)
                lineTo(2.02f, 1.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.52f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(14.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _SendClock20!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock20: ImageVector? = null
