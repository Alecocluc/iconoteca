package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenDismiss24: ImageVector
    get() {
        if (_PenDismiss24 != null) {
            return _PenDismiss24!!
        }
        _PenDismiss24 = ImageVector.Builder(
            name = "PenDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.05f, 5.06f)
                lineToRelative(-3.04f, 3.04f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -7.76f, 7.76f)
                lineTo(9f, 20.06f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.82f)
                lineToRelative(-4.6f, 1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.9f)
                lineToRelative(1.1f, -4.6f)
                arcTo(3.1f, 3.1f, 0f, false, true, 3.94f, 15f)
                lineTo(15.9f, 3.05f)
                close()
                moveTo(22f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _PenDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _PenDismiss24: ImageVector? = null
