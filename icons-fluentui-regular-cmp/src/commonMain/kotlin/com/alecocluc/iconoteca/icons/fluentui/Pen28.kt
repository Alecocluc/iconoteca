package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pen28: ImageVector
    get() {
        if (_Pen28 != null) {
            return _Pen28!!
        }
        _Pen28 = ImageVector.Builder(
            name = "Pen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.85f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -5.56f, 0f)
                lineTo(4.5f, 17.94f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.58f)
                lineToRelative(-1.54f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(5.53f, -1.54f)
                curveToRelative(0.6f, -0.17f, 1.14f, -0.5f, 1.58f, -0.93f)
                lineTo(22.25f, 11.3f)
                curveToRelative(0.63f, 0.69f, 0.62f, 1.76f, -0.05f, 2.43f)
                lineToRelative(-1.98f, 1.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.98f, -1.98f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.05f, -4.55f)
                lineToRelative(1.54f, -1.54f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 0f, -5.56f)
                close()
                moveToRelative(-4.5f, 1.06f)
                arcToRelative(2.43f, 2.43f, 0f, true, true, 3.44f, 3.44f)
                lineTo(9f, 22.44f)
                curveToRelative(-0.26f, 0.26f, -0.58f, 0.44f, -0.93f, 0.54f)
                lineToRelative(-4.24f, 1.19f)
                lineToRelative(1.19f, -4.24f)
                curveToRelative(0.1f, -0.35f, 0.28f, -0.67f, 0.54f, -0.93f)
                lineTo(20.35f, 4.2f)
                close()
            }
        }.build()
        return _Pen28!!
    }

@Suppress("ObjectPropertyName")
private var _Pen28: ImageVector? = null
