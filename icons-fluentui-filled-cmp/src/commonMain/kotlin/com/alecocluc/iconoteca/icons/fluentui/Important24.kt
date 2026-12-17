package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Important24: ImageVector
    get() {
        if (_Important24 != null) {
            return _Important24!!
        }
        _Important24 = ImageVector.Builder(
            name = "Important24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(3.88f, 3.88f, 0f, false, false, -3.88f, 3.88f)
                curveToRelative(0f, 2.92f, 1.21f, 6.55f, 1.82f, 8.2f)
                arcTo(2.19f, 2.19f, 0f, false, false, 12f, 15.5f)
                curveToRelative(0.9f, 0f, 1.74f, -0.54f, 2.06f, -1.42f)
                curveToRelative(0.61f, -1.64f, 1.82f, -5.25f, 1.82f, -8.2f)
                arcTo(3.88f, 3.88f, 0f, false, false, 12f, 2f)
                close()
                moveToRelative(0f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _Important24!!
    }

@Suppress("ObjectPropertyName")
private var _Important24: ImageVector? = null
