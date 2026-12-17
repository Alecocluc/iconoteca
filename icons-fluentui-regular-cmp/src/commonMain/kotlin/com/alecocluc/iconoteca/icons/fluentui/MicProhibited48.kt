package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicProhibited48: ImageVector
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
                moveTo(22f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, false, false, 8.35f, 8f)
                curveToRelative(0.22f, -0.93f, 0.54f, -1.82f, 0.94f, -2.65f)
                arcTo(5.51f, 5.51f, 0f, false, true, 16.5f, 24f)
                verticalLineTo(12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                verticalLineToRelative(12f)
                lineToRelative(-0.01f, 0.39f)
                curveToRelative(0.78f, -0.55f, 1.62f, -1.02f, 2.51f, -1.4f)
                verticalLineTo(12f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                close()
                moveToRelative(0f, 31.25f)
                curveToRelative(0.03f, 1.68f, 0.39f, 3.29f, 1f, 4.76f)
                verticalLineToRelative(2.74f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-5.08f)
                arcTo(14f, 14f, 0f, false, true, 8f, 23.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcTo(11.5f, 11.5f, 0f, false, false, 22f, 35.25f)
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
