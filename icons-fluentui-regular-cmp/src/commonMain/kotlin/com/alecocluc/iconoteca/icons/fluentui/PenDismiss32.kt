package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenDismiss32: ImageVector
    get() {
        if (_PenDismiss32 != null) {
            return _PenDismiss32!!
        }
        _PenDismiss32 = ImageVector.Builder(
            name = "PenDismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.56f, 3.43f)
                curveToRelative(-1.9f, -1.9f, -5f, -1.9f, -6.91f, 0f)
                lineToRelative(-17.3f, 17.3f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, -1f, 1.84f)
                lineToRelative(-1.33f, 6.22f)
                arcToRelative(1f, 1f, 0f, false, false, 1.19f, 1.19f)
                lineToRelative(6.22f, -1.34f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, 1.84f, -1f)
                lineToRelative(2.1f, -2.1f)
                arcTo(9f, 9f, 0f, false, true, 13f, 23.1f)
                lineToRelative(-3.14f, 3.14f)
                curveToRelative(-0.24f, 0.23f, -0.53f, 0.4f, -0.85f, 0.46f)
                lineToRelative(-4.7f, 1f)
                lineToRelative(1f, -4.7f)
                curveToRelative(0.07f, -0.32f, 0.23f, -0.61f, 0.46f, -0.85f)
                lineToRelative(17.3f, -17.3f)
                arcToRelative(2.89f, 2.89f, 0f, false, true, 4.08f, 4.1f)
                lineTo(22.08f, 14f)
                arcToRelative(9f, 9f, 0f, false, true, 2.47f, 0.37f)
                lineToRelative(4.01f, -4.02f)
                curveToRelative(1.91f, -1.91f, 1.91f, -5f, 0f, -6.92f)
                close()
                moveTo(22f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(2.72f, 3.72f)
                lineTo(22f, 21.94f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(20.94f, 23f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(22f, 24.06f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(23.06f, 23f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                close()
            }
        }.build()
        return _PenDismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _PenDismiss32: ImageVector? = null
