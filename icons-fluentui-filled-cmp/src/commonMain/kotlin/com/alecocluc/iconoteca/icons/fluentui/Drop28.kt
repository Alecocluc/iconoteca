package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Drop28: ImageVector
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
            }
        }.build()
        return _Drop28!!
    }

@Suppress("ObjectPropertyName")
private var _Drop28: ImageVector? = null
