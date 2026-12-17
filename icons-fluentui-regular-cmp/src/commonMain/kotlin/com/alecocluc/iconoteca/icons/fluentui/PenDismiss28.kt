package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenDismiss28: ImageVector
    get() {
        if (_PenDismiss28 != null) {
            return _PenDismiss28!!
        }
        _PenDismiss28 = ImageVector.Builder(
            name = "PenDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.85f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -5.56f, 0f)
                lineTo(4.5f, 17.94f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.58f)
                lineToRelative(-1.54f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(5.53f, -1.54f)
                curveToRelative(0.6f, -0.17f, 1.14f, -0.5f, 1.58f, -0.93f)
                lineToRelative(2f, -2f)
                arcToRelative(7.56f, 7.56f, 0f, false, true, 0.03f, -2.15f)
                lineTo(9f, 22.44f)
                curveToRelative(-0.26f, 0.26f, -0.58f, 0.44f, -0.93f, 0.54f)
                lineToRelative(-4.24f, 1.19f)
                lineToRelative(1.19f, -4.24f)
                curveToRelative(0.1f, -0.35f, 0.28f, -0.67f, 0.54f, -0.93f)
                lineTo(20.35f, 4.2f)
                arcToRelative(2.43f, 2.43f, 0f, true, true, 3.44f, 3.44f)
                lineToRelative(-5.44f, 5.44f)
                arcToRelative(7.56f, 7.56f, 0f, false, true, 2.14f, -0.02f)
                lineToRelative(4.36f, -4.36f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 0f, -5.56f)
                close()
                moveTo(26f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.64f, -2.65f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-2.65f, -2.64f)
                close()
            }
        }.build()
        return _PenDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _PenDismiss28: ImageVector? = null
