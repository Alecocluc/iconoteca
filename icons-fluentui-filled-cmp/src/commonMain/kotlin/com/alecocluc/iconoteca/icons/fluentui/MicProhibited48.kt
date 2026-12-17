package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicProhibited48: ImageVector
    get() {
        if (_MicProhibited48 != null) {
            return _MicProhibited48!!
        }
        _MicProhibited48 = ImageVector.Builder(
            name = "MicProhibited48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(13.03f, 13.03f, 0f, false, false, -7.65f, 9f)
                horizontalLineTo(22f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(12f)
                close()
                moveToRelative(8f, 23.25f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, -11.5f, -11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 12.5f, 13.92f)
                verticalLineToRelative(5.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-2.74f)
                arcToRelative(12.95f, 12.95f, 0f, false, true, -1f, -4.76f)
                close()
                moveTo(35f, 46f)
                arcToRelative(11f, 11f, 0f, true, true, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, 22f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(9f, 9f, 0f, false, false, 7.03f, -14.62f)
                lineTo(29.38f, 42.03f)
                arcTo(8.96f, 8.96f, 0f, false, false, 35f, 44f)
                close()
                moveToRelative(-7.03f, -3.38f)
                lineToRelative(12.65f, -12.65f)
                arcToRelative(9f, 9f, 0f, false, false, -12.65f, 12.65f)
                close()
            }
        }.build()
        return _MicProhibited48!!
    }

@Suppress("ObjectPropertyName")
private var _MicProhibited48: ImageVector? = null
