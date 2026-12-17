package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drop28: ImageVector
    get() {
        if (_Drop28 != null) {
            return _Drop28!!
        }
        _Drop28 = ImageVector.Builder(
            name = "Drop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.47f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                curveToRelative(0.52f, 0.52f, 2.5f, 2.61f, 4.34f, 5.32f)
                curveToRelative(1.82f, 2.66f, 3.63f, 6.08f, 3.63f, 9.21f)
                curveToRelative(0f, 3.04f, -0.92f, 5.37f, -2.49f, 6.95f)
                arcTo(8.32f, 8.32f, 0f, false, true, 14f, 26f)
                curveToRelative(-2.3f, 0f, -4.44f, -0.73f, -6.01f, -2.3f)
                curveToRelative(-1.57f, -1.58f, -2.49f, -3.9f, -2.49f, -6.95f)
                curveToRelative(0f, -3.13f, 1.8f, -6.55f, 3.63f, -9.21f)
                curveToRelative(1.85f, -2.7f, 3.82f, -4.8f, 4.34f, -5.32f)
                close()
                moveTo(14f, 3.84f)
                curveToRelative(-0.8f, 0.87f, -2.26f, 2.53f, -3.63f, 4.54f)
                curveTo(8.57f, 11.02f, 7f, 14.1f, 7f, 16.75f)
                curveToRelative(0f, 2.74f, 0.82f, 4.65f, 2.05f, 5.89f)
                arcTo(6.83f, 6.83f, 0f, false, false, 14f, 24.5f)
                curveToRelative(1.98f, 0f, 3.71f, -0.63f, 4.95f, -1.86f)
                curveTo(20.18f, 21.4f, 21f, 19.49f, 21f, 16.75f)
                curveToRelative(0f, -2.65f, -1.57f, -5.73f, -3.37f, -8.37f)
                arcTo(41.01f, 41.01f, 0f, false, false, 14f, 3.84f)
                close()
            }
        }.build()
        return _Drop28!!
    }

@Suppress("ObjectPropertyName")
private var _Drop28: ImageVector? = null
