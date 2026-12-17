package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AdsClick: ImageVector
    get() {
        if (_AdsClick != null) {
            return _AdsClick!!
        }
        _AdsClick = ImageVector.Builder(
            name = "AdsClick",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.71f, 17.99f)
                arcTo(5.993f, 5.993f, 0f, false, true, 6f, 12f)
                curveToRelative(0f, -3.31f, 2.69f, -6f, 6f, -6f)
                curveToRelative(3.22f, 0f, 5.84f, 2.53f, 5.99f, 5.71f)
                lineToRelative(-2.1f, -0.63f)
                arcToRelative(3.999f, 3.999f, 0f, true, false, -4.81f, 4.81f)
                lineToRelative(0.63f, 2.1f)
                close()
                moveTo(22f, 12f)
                curveToRelative(0f, 0.3f, -0.01f, 0.6f, -0.04f, 0.9f)
                lineToRelative(-1.97f, -0.59f)
                curveToRelative(0.01f, -0.1f, 0.01f, -0.21f, 0.01f, -0.31f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                reflectiveCurveToRelative(-8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                curveToRelative(0.1f, 0f, 0.21f, 0f, 0.31f, -0.01f)
                lineToRelative(0.59f, 1.97f)
                curveToRelative(-0.3f, 0.03f, -0.6f, 0.04f, -0.9f, 0.04f)
                curveToRelative(-5.52f, 0f, -10f, -4.48f, -10f, -10f)
                reflectiveCurveTo(6.48f, 2f, 12f, 2f)
                reflectiveCurveToRelative(10f, 4.48f, 10f, 10f)
                close()
                moveToRelative(-3.77f, 4.26f)
                lineToRelative(2.27f, -0.76f)
                curveToRelative(0.46f, -0.15f, 0.45f, -0.81f, -0.01f, -0.95f)
                lineToRelative(-7.6f, -2.28f)
                curveToRelative(-0.38f, -0.11f, -0.74f, 0.24f, -0.62f, 0.62f)
                lineToRelative(2.28f, 7.6f)
                curveToRelative(0.14f, 0.47f, 0.8f, 0.48f, 0.95f, 0.01f)
                lineToRelative(0.76f, -2.27f)
                lineToRelative(3.91f, 3.91f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0f)
                lineToRelative(1.27f, -1.27f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(-3.92f, -3.9f)
                close()
            }
        }.build()
        return _AdsClick!!
    }

@Suppress("ObjectPropertyName")
private var _AdsClick: ImageVector? = null
