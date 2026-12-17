package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenDismiss32: ImageVector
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
                moveTo(21.65f, 3.43f)
                arcToRelative(4.89f, 4.89f, 0f, true, true, 6.91f, 6.92f)
                lineToRelative(-4.01f, 4.02f)
                arcToRelative(9f, 9f, 0f, false, false, -11.18f, 11.18f)
                lineToRelative(-2.1f, 2.1f)
                curveToRelative(-0.5f, 0.5f, -1.14f, 0.85f, -1.84f, 1f)
                lineToRelative(-6.22f, 1.33f)
                arcToRelative(1f, 1f, 0f, false, true, -1.19f, -1.19f)
                lineToRelative(1.34f, -6.22f)
                curveToRelative(0.14f, -0.7f, 0.5f, -1.34f, 1f, -1.84f)
                lineToRelative(17.29f, -17.3f)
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
