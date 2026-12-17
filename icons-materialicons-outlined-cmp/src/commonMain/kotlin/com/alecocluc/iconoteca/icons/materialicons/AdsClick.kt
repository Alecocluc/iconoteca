package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AdsClick: ImageVector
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
                lineTo(22f, 15f)
                lineToRelative(-10f, -3f)
                lineToRelative(3f, 10f)
                lineToRelative(1.26f, -3.77f)
                lineToRelative(4.27f, 4.27f)
                lineToRelative(1.98f, -1.98f)
                lineToRelative(-4.28f, -4.26f)
                close()
            }
        }.build()
        return _AdsClick!!
    }

@Suppress("ObjectPropertyName")
private var _AdsClick: ImageVector? = null
