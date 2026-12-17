package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pen28: ImageVector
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
                moveTo(19.29f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, true, true, 5.56f, 5.56f)
                lineToRelative(-1.54f, 1.54f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.05f, 4.55f)
                lineToRelative(-1.98f, 1.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.98f, -1.98f)
                curveToRelative(0.67f, -0.67f, 0.68f, -1.74f, 0.05f, -2.43f)
                lineTo(10.06f, 23.5f)
                curveToRelative(-0.44f, 0.44f, -0.98f, 0.76f, -1.58f, 0.93f)
                lineToRelative(-5.53f, 1.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.54f, -5.53f)
                curveToRelative(0.17f, -0.6f, 0.5f, -1.14f, 0.93f, -1.58f)
                lineTo(19.3f, 3.15f)
                close()
            }
        }.build()
        return _Pen28!!
    }

@Suppress("ObjectPropertyName")
private var _Pen28: ImageVector? = null
