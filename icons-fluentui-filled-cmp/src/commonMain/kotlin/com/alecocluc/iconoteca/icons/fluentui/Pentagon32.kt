package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pentagon32: ImageVector
    get() {
        if (_Pentagon32 != null) {
            return _Pentagon32!!
        }
        _Pentagon32 = ImageVector.Builder(
            name = "Pentagon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.91f, 2.6f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.82f, 0f)
                lineTo(3.85f, 10.04f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.18f, 3.64f)
                lineToRelative(3.9f, 12.04f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.1f, 2.24f)
                horizontalLineToRelative(12.66f)
                curveToRelative(1.4f, 0f, 2.66f, -0.9f, 3.1f, -2.24f)
                lineToRelative(3.9f, -12.04f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.18f, -3.64f)
                lineTo(17.91f, 2.6f)
                close()
            }
        }.build()
        return _Pentagon32!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon32: ImageVector? = null
