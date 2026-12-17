package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.JoinInner: ImageVector
    get() {
        if (_JoinInner != null) {
            return _JoinInner!!
        }
        _JoinInner = ImageVector.Builder(
            name = "JoinInner",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.68f, 6.8f)
                curveToRelative(-0.39f, -0.35f, -0.98f, -0.35f, -1.37f, 0f)
                curveTo(9.35f, 8.56f, 9f, 10.84f, 9f, 12f)
                curveToRelative(0f, 1.15f, 0.35f, 3.44f, 2.32f, 5.2f)
                curveToRelative(0.39f, 0.35f, 0.98f, 0.35f, 1.37f, 0f)
                curveTo(14.65f, 15.44f, 15f, 13.16f, 15f, 12f)
                curveToRelative(0f, -1.15f, -0.35f, -3.44f, -2.32f, -5.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.04f, 16.87f)
                curveToRelative(-0.33f, 0.08f, -0.68f, 0.13f, -1.04f, 0.13f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                curveToRelative(0.36f, 0f, 0.71f, 0.05f, 1.04f, 0.13f)
                curveToRelative(0.39f, -0.56f, 0.88f, -1.12f, 1.49f, -1.63f)
                curveTo(9.75f, 5.19f, 8.9f, 5f, 8f, 5f)
                curveToRelative(-3.86f, 0f, -7f, 3.14f, -7f, 7f)
                reflectiveCurveToRelative(3.14f, 7f, 7f, 7f)
                curveToRelative(0.9f, 0f, 1.75f, -0.19f, 2.53f, -0.5f)
                curveToRelative(-0.61f, -0.51f, -1.1f, -1.07f, -1.49f, -1.63f)
                close()
                moveTo(16f, 5f)
                curveToRelative(-0.9f, 0f, -1.75f, 0.19f, -2.53f, 0.5f)
                curveToRelative(0.61f, 0.51f, 1.1f, 1.07f, 1.49f, 1.63f)
                curveToRelative(0.33f, -0.08f, 0.68f, -0.13f, 1.04f, -0.13f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                curveToRelative(-0.36f, 0f, -0.71f, -0.05f, -1.04f, -0.13f)
                curveToRelative(-0.39f, 0.56f, -0.88f, 1.12f, -1.49f, 1.63f)
                curveToRelative(0.78f, 0.31f, 1.63f, 0.5f, 2.53f, 0.5f)
                curveToRelative(3.86f, 0f, 7f, -3.14f, 7f, -7f)
                reflectiveCurveToRelative(-3.14f, -7f, -7f, -7f)
                close()
            }
        }.build()
        return _JoinInner!!
    }

@Suppress("ObjectPropertyName")
private var _JoinInner: ImageVector? = null
