package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pen24: ImageVector
    get() {
        if (_Pen24 != null) {
            return _Pen24!!
        }
        _Pen24 = ImageVector.Builder(
            name = "Pen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.05f, 5.06f)
                lineToRelative(-0.89f, 0.89f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.6f)
                lineToRelative(-1.79f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(19f, 12.53f)
                curveToRelative(0.68f, -0.68f, 0.68f, -1.79f, 0f, -2.47f)
                lineToRelative(-10f, 10f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.82f)
                lineToRelative(-4.6f, 1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.9f)
                lineToRelative(1.1f, -4.6f)
                arcTo(3.1f, 3.1f, 0f, false, true, 3.94f, 15f)
                lineTo(15.9f, 3.05f)
                close()
            }
        }.build()
        return _Pen24!!
    }

@Suppress("ObjectPropertyName")
private var _Pen24: ImageVector? = null
