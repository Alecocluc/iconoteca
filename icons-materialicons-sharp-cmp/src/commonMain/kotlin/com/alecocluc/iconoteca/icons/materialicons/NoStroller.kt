package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoStroller: ImageVector
    get() {
        if (_NoStroller != null) {
            return _NoStroller!!
        }
        _NoStroller = ImageVector.Builder(
            name = "NoStroller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.91f, 8.08f)
                lineTo(6.53f, 3.7f)
                curveTo(7.6f, 3.25f, 8.77f, 3f, 10f, 3f)
                curveToRelative(1.56f, 0f, 3.03f, 0.4f, 4.3f, 1.1f)
                lineToRelative(-3.39f, 3.98f)
                close()
                moveToRelative(10.28f, 13.11f)
                lineToRelative(-4.78f, -4.78f)
                lineToRelative(-5.75f, -5.75f)
                lineToRelative(-7.85f, -7.85f)
                lineToRelative(-1.42f, 1.41f)
                lineToRelative(7.97f, 7.97f)
                lineTo(5.27f, 17f)
                horizontalLineToRelative(8.9f)
                lineToRelative(1.13f, 1.13f)
                curveToRelative(-0.88f, 0.33f, -1.47f, 1.25f, -1.26f, 2.28f)
                curveToRelative(0.15f, 0.76f, 0.78f, 1.39f, 1.54f, 1.54f)
                curveToRelative(1.03f, 0.21f, 1.95f, -0.38f, 2.28f, -1.26f)
                lineToRelative(1.91f, 1.91f)
                lineToRelative(1.42f, -1.41f)
                close()
                moveTo(6f, 18f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveTo(17f, 6.27f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.77f, 0f, 1.35f, 0.66f, 1.35f, 1.48f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.52f)
                curveTo(22f, 4.56f, 20.52f, 3f, 18.65f, 3f)
                curveToRelative(-1.66f, 0f, -2.54f, 1.27f, -3.18f, 2.03f)
                lineToRelative(-3.5f, 4.11f)
                lineTo(17f, 14.17f)
                verticalLineToRelative(-7.9f)
                close()
            }
        }.build()
        return _NoStroller!!
    }

@Suppress("ObjectPropertyName")
private var _NoStroller: ImageVector? = null
