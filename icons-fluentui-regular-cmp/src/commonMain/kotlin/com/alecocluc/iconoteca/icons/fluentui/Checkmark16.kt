package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkmark16: ImageVector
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
                moveTo(13.86f, 3.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.02f, 0.7f)
                lineToRelative(-7.93f, 7.48f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.84f, -0.02f)
                lineTo(2.4f, 9.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.72f, -0.7f)
                lineToRelative(2.4f, 2.44f)
                lineToRelative(7.65f, -7.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.02f)
                close()
            }
        }.build()
        return _Checkmark16!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark16: ImageVector? = null
