package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenDismiss48: ImageVector
    get() {
        if (_PenDismiss48 != null) {
            return _PenDismiss48!!
        }
        _PenDismiss48 = ImageVector.Builder(
            name = "PenDismiss48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.97f, 6.03f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, -9.76f, 0f)
                lineTo(8.04f, 30.2f)
                arcToRelative(6f, 6f, 0f, false, false, -1.57f, 2.76f)
                lineToRelative(-2.43f, 9.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(9.49f, -2.42f)
                arcToRelative(6f, 6f, 0f, false, false, 2.76f, -1.58f)
                lineToRelative(2.44f, -2.44f)
                arcToRelative(13.07f, 13.07f, 0f, false, true, -0.23f, -3.3f)
                lineToRelative(-3.98f, 3.98f)
                curveToRelative(-0.45f, 0.44f, -1f, 0.76f, -1.61f, 0.91f)
                lineToRelative(-7.45f, 1.9f)
                lineToRelative(1.9f, -7.44f)
                curveToRelative(0.16f, -0.6f, 0.48f, -1.16f, 0.93f, -1.6f)
                lineTo(33.97f, 7.78f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 6.24f, 6.24f)
                lineToRelative(-8f, 8f)
                arcToRelative(13.2f, 13.2f, 0f, false, true, 3.31f, 0.21f)
                lineToRelative(6.45f, -6.45f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, 0f, -9.76f)
                close()
                moveTo(44f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-5.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(33f, 33.58f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(31.58f, 35f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(33f, 36.42f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(34.42f, 35f)
                lineToRelative(4.3f, -4.3f)
                close()
            }
        }.build()
        return _PenDismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _PenDismiss48: ImageVector? = null
