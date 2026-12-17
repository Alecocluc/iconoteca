package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark20: ImageVector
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
                moveTo(7.03f, 13.9f)
                lineTo(3.56f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.12f, 1f)
                lineToRelative(4f, 4.5f)
                curveToRelative(0.29f, 0.32f, 0.79f, 0.34f, 1.09f, 0.03f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-9.94f, 9.94f)
                close()
            }
        }.build()
        return _Checkmark20!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark20: ImageVector? = null
