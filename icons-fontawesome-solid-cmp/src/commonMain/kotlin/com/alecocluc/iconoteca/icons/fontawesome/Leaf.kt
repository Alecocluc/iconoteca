package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Leaf: ImageVector
    get() {
        if (_Leaf != null) {
            return _Leaf!!
        }
        _Leaf = ImageVector.Builder(
            name = "Leaf",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(471.3f, 6.7f)
                curveTo(477.7f, 0.6f, 487f, -1.6f, 495.6f, 1.2f)
                curveTo(505.4f, 4.5f, 512f, 13.7f, 512f, 24f)
                lineToRelative(0f, 186.9f)
                curveToRelative(0f, 131.2f, -108.1f, 237.1f, -238.8f, 237.1f)
                curveToRelative(-77f, 0f, -143.4f, -49.5f, -167.5f, -118.7f)
                curveToRelative(-35.4f, 30.8f, -57.7f, 76.1f, -57.7f, 126.7f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveTo(0f, 469.3f, 0f, 456f)
                curveTo(0f, 381.1f, 38.2f, 315.1f, 96.1f, 276.3f)
                curveTo(131.4f, 252.7f, 173.5f, 240f, 216f, 240f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                curveToRelative(-39.7f, 0f, -77.3f, 8.8f, -111f, 24.5f)
                curveToRelative(23.3f, -70f, 89.2f, -120.5f, 167f, -120.5f)
                curveToRelative(66.4f, 0f, 115.8f, -22.1f, 148.7f, -44f)
                curveToRelative(19.2f, -12.8f, 35.5f, -28.1f, 50.7f, -45.3f)
                close()
            }
        }.build()
        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null
