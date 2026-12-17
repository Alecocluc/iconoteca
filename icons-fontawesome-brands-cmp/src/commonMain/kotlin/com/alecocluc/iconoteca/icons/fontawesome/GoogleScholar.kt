package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GoogleScholar: ImageVector
    get() {
        if (_GoogleScholar != null) {
            return _GoogleScholar!!
        }
        _GoogleScholar = ImageVector.Builder(
            name = "GoogleScholar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390.9f, 298.5f)
                reflectiveCurveToRelative(0f, 0.1f, 0.1f, 0.1f)
                curveToRelative(9.2f, 19.4f, 14.4f, 41.1f, 14.4f, 64f)
                curveToRelative(-0.1f, 82.5f, -66.9f, 149.4f, -149.4f, 149.4f)
                reflectiveCurveTo(106.7f, 445.1f, 106.7f, 362.7f)
                curveToRelative(0f, -22.9f, 5.2f, -44.6f, 14.4f, -64f)
                curveToRelative(1.7f, -3.6f, 3.6f, -7.2f, 5.6f, -10.7f)
                curveToRelative(4.4f, -7.6f, 9.4f, -14.7f, 15f, -21.3f)
                curveToRelative(27.4f, -32.6f, 68.5f, -53.3f, 114.4f, -53.3f)
                curveToRelative(33.6f, 0f, 64.6f, 11.1f, 89.6f, 29.9f)
                curveToRelative(9.1f, 6.9f, 17.4f, 14.7f, 24.8f, 23.5f)
                curveToRelative(5.6f, 6.6f, 10.6f, 13.8f, 15f, 21.3f)
                curveToRelative(2f, 3.4f, 3.8f, 7f, 5.5f, 10.5f)
                lineToRelative(-0.1f, -0.1f)
                close()
                moveToRelative(26.4f, -18.8f)
                curveToRelative(-30.1f, -58.4f, -91f, -98.4f, -161.3f, -98.4f)
                reflectiveCurveToRelative(-131.2f, 40f, -161.3f, 98.4f)
                lineToRelative(-94.7f, -77f)
                lineToRelative(256f, -202.7f)
                lineToRelative(256f, 202.7f)
                lineToRelative(-94.7f, 77.1f)
                lineToRelative(0f, -0.1f)
                close()
            }
        }.build()
        return _GoogleScholar!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleScholar: ImageVector? = null
