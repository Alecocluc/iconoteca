package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.SendClock32: ImageVector
    get() {
        if (_SendClock32 != null) {
            return _SendClock32!!
        }
        _SendClock32 = ImageVector.Builder(
            name = "SendClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.08f, 3.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, -1.8f)
                lineToRelative(24.99f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.5f, 2.28f)
                curveToRelative(-0.25f, -0.23f, -0.5f, -0.45f, -0.77f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.18f, -0.75f)
                lineToRelative(-25f, -12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.61f)
                lineToRelative(3.9f, 11.84f)
                horizontalLineTo(18.5f)
                curveToRelative(0.18f, 0f, 0.34f, 0.1f, 0.43f, 0.25f)
                curveToRelative(-0.38f, 0.22f, -0.75f, 0.47f, -1.09f, 0.75f)
                horizontalLineTo(6.93f)
                lineToRelative(-3.9f, 11.84f)
                curveToRelative(-0.14f, 0.42f, 0.3f, 0.8f, 0.7f, 0.6f)
                lineToRelative(10.77f, -5.38f)
                curveToRelative(0f, 0.37f, 0.03f, 0.73f, 0.07f, 1.08f)
                lineToRelative(-10.4f, 5.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, -1.81f)
                lineTo(6.05f, 16f)
                lineTo(2.08f, 3.97f)
                close()
                moveTo(23.5f, 31f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(-0.25f, -12.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(23f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _SendClock32!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock32: ImageVector? = null
