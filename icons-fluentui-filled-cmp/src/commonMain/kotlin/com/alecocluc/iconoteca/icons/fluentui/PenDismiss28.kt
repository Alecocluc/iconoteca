package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenDismiss28: ImageVector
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
                moveTo(19.29f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, true, true, 5.56f, 5.56f)
                lineToRelative(-4.36f, 4.36f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -8.43f, 8.43f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.44f, 0.44f, -0.98f, 0.76f, -1.58f, 0.93f)
                lineToRelative(-5.53f, 1.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.54f, -5.53f)
                curveToRelative(0.17f, -0.6f, 0.5f, -1.14f, 0.93f, -1.58f)
                lineTo(19.3f, 3.15f)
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
