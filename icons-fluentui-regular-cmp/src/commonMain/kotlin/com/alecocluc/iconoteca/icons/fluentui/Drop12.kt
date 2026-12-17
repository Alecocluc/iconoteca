package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drop12: ImageVector
    get() {
        if (_Drop12 != null) {
            return _Drop12!!
        }
        _Drop12 = ImageVector.Builder(
            name = "Drop12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                curveToRelative(0.26f, 0.25f, 1.04f, 1.03f, 1.75f, 2.07f)
                arcTo(6.99f, 6.99f, 0f, false, true, 9.5f, 7f)
                curveToRelative(0f, 1.34f, -0.36f, 2.35f, -1.02f, 3.03f)
                curveToRelative(-0.66f, 0.69f, -1.55f, 0.97f, -2.48f, 0.97f)
                curveToRelative(-0.93f, 0f, -1.82f, -0.28f, -2.48f, -0.97f)
                curveTo(2.86f, 9.35f, 2.5f, 8.33f, 2.5f, 7f)
                curveToRelative(0f, -1.4f, 0.7f, -2.76f, 1.4f, -3.78f)
                arcToRelative(14.9f, 14.9f, 0f, false, true, 1.75f, -2.07f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 1f)
                close()
                moveToRelative(0f, 1.22f)
                curveToRelative(-0.34f, 0.35f, -0.82f, 0.9f, -1.28f, 1.56f)
                arcTo(6.02f, 6.02f, 0f, false, false, 3.5f, 7f)
                curveToRelative(0f, 1.16f, 0.31f, 1.9f, 0.74f, 2.34f)
                curveToRelative(0.42f, 0.44f, 1.03f, 0.66f, 1.76f, 0.66f)
                reflectiveCurveToRelative(1.34f, -0.22f, 1.76f, -0.66f)
                curveTo(8.2f, 8.9f, 8.5f, 8.16f, 8.5f, 7f)
                curveToRelative(0f, -1.1f, -0.56f, -2.24f, -1.22f, -3.22f)
                curveToRelative(-0.46f, -0.66f, -0.94f, -1.2f, -1.28f, -1.56f)
                close()
            }
        }.build()
        return _Drop12!!
    }

@Suppress("ObjectPropertyName")
private var _Drop12: ImageVector? = null
