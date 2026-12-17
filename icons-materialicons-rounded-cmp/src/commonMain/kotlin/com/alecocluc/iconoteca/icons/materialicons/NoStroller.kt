package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoStroller: ImageVector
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
                moveTo(8f, 20f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(6.3f, -15.9f)
                arcToRelative(8.88f, 8.88f, 0f, false, false, -7.76f, -0.39f)
                lineToRelative(4.37f, 4.37f)
                lineTo(14.3f, 4.1f)
                close()
                moveToRelative(6.19f, 17.8f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-9.82f, -9.82f)
                lineToRelative(-7.16f, -7.16f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(7.26f, 7.26f)
                lineTo(6.7f, 15.3f)
                curveToRelative(-0.55f, 0.65f, -0.09f, 1.65f, 0.76f, 1.65f)
                horizontalLineToRelative(6.66f)
                lineToRelative(1.17f, 1.17f)
                curveToRelative(-0.88f, 0.33f, -1.47f, 1.25f, -1.26f, 2.28f)
                curveToRelative(0.15f, 0.76f, 0.78f, 1.39f, 1.54f, 1.54f)
                curveToRelative(1.03f, 0.21f, 1.95f, -0.38f, 2.28f, -1.26f)
                lineToRelative(1.2f, 1.2f)
                curveToRelative(0.41f, 0.41f, 1.04f, 0.41f, 1.44f, 0.02f)
                close()
                moveTo(17f, 6.27f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.68f, 0f, 1.22f, 0.52f, 1.33f, 1.21f)
                curveToRelative(0.1f, 0.45f, 0.5f, 0.79f, 0.98f, 0.79f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                curveToRelative(0f, -0.06f, 0f, -0.11f, -0.01f, -0.16f)
                verticalLineToRelative(-0.01f)
                curveTo(21.65f, 4.22f, 20.3f, 3f, 18.65f, 3f)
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
