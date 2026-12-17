package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Drop20: ImageVector
    get() {
        if (_Drop20 != null) {
            return _Drop20!!
        }
        _Drop20 = ImageVector.Builder(
            name = "Drop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.65f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                curveToRelative(0.54f, 0.53f, 1.8f, 2.06f, 2.95f, 3.9f)
                curveToRelative(1.13f, 1.82f, 2.2f, 4.05f, 2.2f, 5.95f)
                curveToRelative(0f, 1.84f, -0.53f, 3.35f, -1.5f, 4.4f)
                arcToRelative(5.3f, 5.3f, 0f, false, true, -4f, 1.6f)
                curveToRelative(-1.61f, 0f, -3f, -0.54f, -4f, -1.6f)
                arcTo(6.29f, 6.29f, 0f, false, true, 4.5f, 12f)
                curveToRelative(0f, -1.9f, 1.07f, -4.13f, 2.2f, -5.95f)
                arcToRelative(25.3f, 25.3f, 0f, false, true, 2.95f, -3.9f)
                close()
            }
        }.build()
        return _Drop20!!
    }

@Suppress("ObjectPropertyName")
private var _Drop20: ImageVector? = null
