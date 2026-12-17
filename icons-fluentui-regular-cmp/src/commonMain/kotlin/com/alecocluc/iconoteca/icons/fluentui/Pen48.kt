package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pen48: ImageVector
    get() {
        if (_Pen48 != null) {
            return _Pen48!!
        }
        _Pen48 = ImageVector.Builder(
            name = "Pen48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.97f, 6.02f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, -9.76f, 0f)
                lineTo(8.04f, 30.2f)
                arcToRelative(6f, 6f, 0f, false, false, -1.57f, 2.75f)
                lineToRelative(-2.43f, 9.49f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(9.49f, -2.42f)
                arcToRelative(6f, 6f, 0f, false, false, 2.76f, -1.58f)
                lineTo(37.97f, 19.8f)
                lineToRelative(0.88f, 0.94f)
                curveToRelative(0.65f, 0.68f, 0.63f, 1.76f, -0.04f, 2.43f)
                lineToRelative(-3.44f, 3.45f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(3.45f, -3.44f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 0.1f, -5.91f)
                lineToRelative(-0.94f, -1f)
                lineToRelative(2.23f, -2.24f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, 0f, -9.77f)
                close()
                moveToRelative(-8f, 1.77f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 6.24f, 6.23f)
                lineTo(16.04f, 38.2f)
                curveToRelative(-0.45f, 0.44f, -1f, 0.76f, -1.61f, 0.91f)
                lineToRelative(-7.45f, 1.9f)
                lineToRelative(1.9f, -7.44f)
                curveToRelative(0.16f, -0.6f, 0.48f, -1.16f, 0.93f, -1.6f)
                lineTo(33.97f, 7.78f)
                close()
            }
        }.build()
        return _Pen48!!
    }

@Suppress("ObjectPropertyName")
private var _Pen48: ImageVector? = null
