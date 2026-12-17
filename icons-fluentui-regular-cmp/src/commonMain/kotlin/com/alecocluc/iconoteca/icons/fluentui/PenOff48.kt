package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenOff48: ImageVector
    get() {
        if (_PenOff48 != null) {
            return _PenOff48!!
        }
        _PenOff48 = ImageVector.Builder(
            name = "PenOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(28f, 29.77f)
                lineToRelative(13.87f, 13.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(18.23f, 20f)
                lineTo(8.03f, 30.2f)
                arcToRelative(6f, 6f, 0f, false, false, -1.56f, 2.76f)
                lineToRelative(-2.43f, 9.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(9.49f, -2.42f)
                arcToRelative(6f, 6f, 0f, false, false, 2.76f, -1.58f)
                lineTo(28f, 29.76f)
                close()
                moveTo(26.23f, 28f)
                lineToRelative(-10.2f, 10.2f)
                curveToRelative(-0.44f, 0.44f, -1f, 0.76f, -1.6f, 0.91f)
                lineToRelative(-7.45f, 1.9f)
                lineToRelative(1.9f, -7.44f)
                curveToRelative(0.16f, -0.6f, 0.48f, -1.16f, 0.93f, -1.6f)
                lineTo(20f, 21.76f)
                lineTo(26.22f, 28f)
                close()
                moveToRelative(13.98f, -13.97f)
                lineTo(29.77f, 24.47f)
                lineToRelative(1.77f, 1.76f)
                lineToRelative(6.43f, -6.43f)
                lineToRelative(0.88f, 0.94f)
                curveToRelative(0.65f, 0.68f, 0.63f, 1.76f, -0.04f, 2.43f)
                lineToRelative(-3.44f, 3.45f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(3.45f, -3.44f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0.1f, -5.91f)
                lineToRelative(-0.94f, -1f)
                lineToRelative(2.23f, -2.24f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, -9.76f, -9.76f)
                lineTo(21.77f, 16.47f)
                lineToRelative(1.77f, 1.76f)
                lineTo(33.97f, 7.8f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 6.24f, 6.24f)
                close()
            }
        }.build()
        return _PenOff48!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff48: ImageVector? = null
