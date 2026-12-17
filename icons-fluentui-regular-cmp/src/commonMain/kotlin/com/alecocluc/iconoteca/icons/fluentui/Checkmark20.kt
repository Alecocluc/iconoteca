package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkmark20: ImageVector
    get() {
        if (_Checkmark20 != null) {
            return _Checkmark20!!
        }
        _Checkmark20 = ImageVector.Builder(
            name = "Checkmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.37f, 10.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0.66f)
                lineToRelative(4f, 4.5f)
                curveToRelative(0.19f, 0.22f, 0.52f, 0.23f, 0.72f, 0.02f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7.02f, 14.27f)
                lineToRelative(-3.65f, -4.1f)
                close()
            }
        }.build()
        return _Checkmark20!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark20: ImageVector? = null
