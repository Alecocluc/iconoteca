package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drop16: ImageVector
    get() {
        if (_Drop16 != null) {
            return _Drop16!!
        }
        _Drop16 = ImageVector.Builder(
            name = "Drop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.65f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                curveToRelative(0.27f, 0.26f, 1.41f, 1.45f, 2.5f, 3f)
                curveTo(11.92f, 5.68f, 13f, 7.67f, 13f, 9.5f)
                curveToRelative(0f, 1.78f, -0.58f, 3.16f, -1.52f, 4.1f)
                curveTo(10.55f, 14.54f, 9.3f, 15f, 8f, 15f)
                curveToRelative(-1.3f, 0f, -2.55f, -0.46f, -3.48f, -1.4f)
                arcTo(5.63f, 5.63f, 0f, false, true, 3f, 9.5f)
                curveToRelative(0f, -1.83f, 1.08f, -3.82f, 2.15f, -5.35f)
                arcToRelative(24.33f, 24.33f, 0f, false, true, 2.5f, -3f)
                close()
                moveTo(5.97f, 4.72f)
                curveTo(4.92f, 6.23f, 4f, 8f, 4f, 9.5f)
                curveToRelative(0f, 1.56f, 0.5f, 2.67f, 1.22f, 3.4f)
                curveToRelative(0.73f, 0.73f, 1.72f, 1.1f, 2.78f, 1.1f)
                curveToRelative(1.06f, 0f, 2.05f, -0.37f, 2.78f, -1.1f)
                arcTo(4.64f, 4.64f, 0f, false, false, 12f, 9.5f)
                curveToRelative(0f, -1.5f, -0.92f, -3.27f, -1.97f, -4.78f)
                curveToRelative(-0.77f, -1.1f, -1.57f, -2f, -2.03f, -2.5f)
                curveToRelative(-0.46f, 0.5f, -1.26f, 1.4f, -2.03f, 2.5f)
                close()
            }
        }.build()
        return _Drop16!!
    }

@Suppress("ObjectPropertyName")
private var _Drop16: ImageVector? = null
