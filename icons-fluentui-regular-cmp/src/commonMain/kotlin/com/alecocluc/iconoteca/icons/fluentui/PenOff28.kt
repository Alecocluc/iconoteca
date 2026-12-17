package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenOff28: ImageVector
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
                moveTo(10.69f, 11.75f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-8.47f, -8.47f)
                lineToRelative(-6.19f, 6.19f)
                curveToRelative(-0.44f, 0.44f, -0.98f, 0.76f, -1.58f, 0.93f)
                lineToRelative(-5.53f, 1.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.54f, -5.53f)
                curveToRelative(0.17f, -0.6f, 0.5f, -1.14f, 0.93f, -1.58f)
                lineToRelative(6.19f, -6.19f)
                close()
                moveToRelative(4.5f, 4.5f)
                lineToRelative(-3.44f, -3.44f)
                lineTo(5.56f, 19f)
                curveToRelative(-0.26f, 0.26f, -0.44f, 0.58f, -0.54f, 0.93f)
                lineToRelative(-1.19f, 4.24f)
                lineToRelative(4.24f, -1.19f)
                curveToRelative(0.35f, -0.1f, 0.67f, -0.28f, 0.93f, -0.54f)
                lineToRelative(6.19f, -6.19f)
                close()
                moveTo(12.8f, 9.63f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(6.48f, -6.48f)
                arcToRelative(2.43f, 2.43f, 0f, true, true, 3.44f, 3.44f)
                lineToRelative(-6.48f, 6.48f)
                lineToRelative(1.06f, 1.06f)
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
