package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pen48: ImageVector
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
                moveTo(32.2f, 6.03f)
                arcToRelative(6.9f, 6.9f, 0f, true, true, 9.77f, 9.76f)
                lineToRelative(-2.23f, 2.24f)
                lineToRelative(0.94f, 1f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -0.1f, 5.9f)
                lineToRelative(-3.45f, 3.45f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(3.44f, -3.45f)
                curveToRelative(0.67f, -0.67f, 0.69f, -1.75f, 0.04f, -2.43f)
                lineToRelative(-0.88f, -0.94f)
                lineToRelative(-20.16f, 20.16f)
                arcToRelative(6f, 6f, 0f, false, true, -2.76f, 1.58f)
                lineToRelative(-9.49f, 2.42f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.52f, -1.52f)
                lineToRelative(2.43f, -9.49f)
                arcToRelative(6f, 6f, 0f, false, true, 1.57f, -2.75f)
                lineTo(32.2f, 6.03f)
                close()
            }
        }.build()
        return _Pen48!!
    }

@Suppress("ObjectPropertyName")
private var _Pen48: ImageVector? = null
