package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark16: ImageVector
    get() {
        if (_Checkmark16 != null) {
            return _Checkmark16!!
        }
        _Checkmark16 = ImageVector.Builder(
            name = "Checkmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.05f, 3.49f)
                curveToRelative(0.28f, 0.3f, 0.27f, 0.77f, -0.04f, 1.06f)
                lineToRelative(-7.93f, 7.47f)
                arcTo(0.85f, 0.85f, 0f, false, true, 4.9f, 12f)
                lineTo(2.22f, 9.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.24f, 2.27f)
                lineToRelative(7.47f, -7.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.04f)
                close()
            }
        }.build()
        return _Checkmark16!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark16: ImageVector? = null
