package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallForward48: ImageVector
    get() {
        if (_CallForward48 != null) {
            return _CallForward48!!
        }
        _CallForward48 = ImageVector.Builder(
            name = "CallForward48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.28f, 4.7f)
                curveToRelative(2.12f, -0.3f, 4.43f, 0.3f, 6.35f, 1.74f)
                arcToRelative(4.23f, 4.23f, 0f, false, true, 1.64f, 4.06f)
                lineToRelative(-0.7f, 4.32f)
                arcToRelative(4.63f, 4.63f, 0f, false, true, -3.73f, 3.8f)
                lineToRelative(-2.03f, 0.38f)
                curveToRelative(-1.06f, 0.2f, -1.9f, 0.85f, -2.1f, 1.76f)
                curveToRelative(-0.47f, 2f, -0.46f, 4.5f, 0f, 6.48f)
                curveToRelative(0.21f, 0.9f, 1.04f, 1.56f, 2.1f, 1.76f)
                lineToRelative(2.03f, 0.37f)
                arcToRelative(4.63f, 4.63f, 0f, false, true, 3.73f, 3.8f)
                lineToRelative(0.65f, 4.05f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, -1.9f, 4.44f)
                arcToRelative(9f, 9f, 0f, false, true, -6.16f, 1.62f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -5.04f, -3.5f)
                curveToRelative(-1.82f, -3.46f, -3.5f, -8.49f, -3.5f, -15.28f)
                curveToRelative(0f, -6.85f, 1.7f, -12.22f, 3.53f, -16.02f)
                arcToRelative(6.64f, 6.64f, 0f, false, true, 5.13f, -3.78f)
                close()
                moveToRelative(15.85f, 9.17f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(37.73f, 22f)
                horizontalLineTo(23.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(13.98f)
                lineToRelative(-6.36f, 6.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(8.5f, -8.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-8.5f, -8.5f)
                close()
            }
        }.build()
        return _CallForward48!!
    }

@Suppress("ObjectPropertyName")
private var _CallForward48: ImageVector? = null
