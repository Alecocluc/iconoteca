package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenOff28: ImageVector
    get() {
        if (_PenOff28 != null) {
            return _PenOff28!!
        }
        _PenOff28 = ImageVector.Builder(
            name = "PenOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.25f, 17.31f)
                lineToRelative(8.47f, 8.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(8.47f, 8.47f)
                lineToRelative(-6.19f, 6.19f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.58f)
                lineToRelative(-1.54f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(5.53f, -1.54f)
                curveToRelative(0.6f, -0.17f, 1.14f, -0.5f, 1.58f, -0.93f)
                lineToRelative(6.19f, -6.19f)
                close()
                moveToRelative(-3.44f, -7.68f)
                lineToRelative(5.56f, 5.56f)
                lineToRelative(3.88f, -3.88f)
                curveToRelative(0.63f, 0.69f, 0.62f, 1.76f, -0.05f, 2.43f)
                lineToRelative(-1.98f, 1.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.98f, -1.98f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.05f, -4.55f)
                lineToRelative(1.54f, -1.54f)
                arcToRelative(3.93f, 3.93f, 0f, true, false, -5.56f, -5.56f)
                lineTo(12.8f, 9.63f)
                close()
            }
        }.build()
        return _PenOff28!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff28: ImageVector? = null
