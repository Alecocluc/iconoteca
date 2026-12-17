package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Bell: ImageVector
    get() {
        if (_Bell != null) {
            return _Bell!!
        }
        _Bell = ImageVector.Builder(
            name = "Bell",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 9.7f)
                curveTo(118.6f, 45.3f, 56f, 115.4f, 56f, 200f)
                lineToRelative(0f, 14.5f)
                curveToRelative(0f, 37.7f, -10f, 74.7f, -29f, 107.3f)
                lineTo(5.1f, 359.2f)
                curveTo(1.8f, 365f, 0f, 371.5f, 0f, 378.2f)
                curveTo(0f, 399.1f, 16.9f, 416f, 37.8f, 416f)
                lineToRelative(372.4f, 0f)
                curveToRelative(20.9f, 0f, 37.8f, -16.9f, 37.8f, -37.8f)
                curveToRelative(0f, -6.7f, -1.8f, -13.3f, -5.1f, -19f)
                lineTo(421f, 321.7f)
                curveToRelative(-19f, -32.6f, -29f, -69.6f, -29f, -107.3f)
                lineToRelative(0f, -14.5f)
                curveToRelative(0f, -84.6f, -62.6f, -154.7f, -144f, -166.3f)
                lineToRelative(0f, -9.7f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveTo(392.4f, 368f)
                lineToRelative(-336.9f, 0f)
                lineToRelative(12.9f, -22.1f)
                curveTo(91.7f, 306f, 104f, 260.6f, 104f, 214.5f)
                lineToRelative(0f, -14.5f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                reflectiveCurveToRelative(120f, 53.7f, 120f, 120f)
                lineToRelative(0f, 14.5f)
                curveToRelative(0f, 46.2f, 12.3f, 91.5f, 35.5f, 131.4f)
                lineTo(392.4f, 368f)
                close()
                moveTo(156.1f, 464f)
                curveToRelative(9.9f, 28f, 36.6f, 48f, 67.9f, 48f)
                reflectiveCurveToRelative(58f, -20f, 67.9f, -48f)
                lineToRelative(-135.8f, 0f)
                close()
            }
        }.build()
        return _Bell!!
    }

@Suppress("ObjectPropertyName")
private var _Bell: ImageVector? = null
