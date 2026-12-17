package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drop24: ImageVector
    get() {
        if (_Drop24 != null) {
            return _Drop24!!
        }
        _Drop24 = ImageVector.Builder(
            name = "Drop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.47f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                curveToRelative(0.4f, 0.4f, 2f, 2.13f, 3.5f, 4.36f)
                curveTo(17.5f, 8.78f, 19f, 11.63f, 19f, 14.25f)
                curveToRelative(0f, 2.52f, -0.75f, 4.48f, -2.04f, 5.8f)
                arcTo(6.78f, 6.78f, 0f, false, true, 12f, 22f)
                arcToRelative(6.78f, 6.78f, 0f, false, true, -4.96f, -1.94f)
                curveTo(5.74f, 18.73f, 5f, 16.77f, 5f, 14.25f)
                curveToRelative(0f, -2.62f, 1.5f, -5.46f, 2.97f, -7.67f)
                curveToRelative(1.5f, -2.23f, 3.1f, -3.96f, 3.5f, -4.36f)
                close()
                moveToRelative(-2.25f, 5.2f)
                curveToRelative(-1.46f, 2.17f, -2.72f, 4.7f, -2.72f, 6.83f)
                curveToRelative(0f, 2.23f, 0.65f, 3.77f, 1.62f, 4.76f)
                curveToRelative(0.96f, 0.98f, 2.32f, 1.49f, 3.88f, 1.49f)
                reflectiveCurveToRelative(2.92f, -0.5f, 3.88f, -1.5f)
                curveToRelative(0.97f, -0.98f, 1.62f, -2.52f, 1.62f, -4.75f)
                curveToRelative(0f, -2.13f, -1.26f, -4.66f, -2.72f, -6.83f)
                arcTo(33.36f, 33.36f, 0f, false, false, 12f, 3.85f)
                curveToRelative(-0.65f, 0.73f, -1.74f, 2.02f, -2.78f, 3.57f)
                close()
            }
        }.build()
        return _Drop24!!
    }

@Suppress("ObjectPropertyName")
private var _Drop24: ImageVector? = null
