package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Comments: ImageVector
    get() {
        if (_Comments != null) {
            return _Comments!!
        }
        _Comments = ImageVector.Builder(
            name = "Comments",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 144f)
                curveToRelative(0f, 97.2f, -86f, 176f, -192f, 176f)
                curveToRelative(-26.7f, 0f, -52.1f, -5f, -75.2f, -14f)
                lineTo(35.2f, 349.2f)
                curveToRelative(-9.3f, 4.9f, -20.7f, 3.2f, -28.2f, -4.2f)
                reflectiveCurveToRelative(-9.2f, -18.9f, -4.2f, -28.2f)
                lineToRelative(35.6f, -67.2f)
                curveTo(14.3f, 220.2f, 0f, 183.6f, 0f, 144f)
                curveTo(0f, 46.8f, 86f, -32f, 192f, -32f)
                reflectiveCurveTo(384f, 46.8f, 384f, 144f)
                close()
                moveToRelative(0f, 368f)
                curveToRelative(-94.1f, 0f, -172.4f, -62.1f, -188.8f, -144f)
                curveToRelative(120f, -1.5f, 224.3f, -86.9f, 235.8f, -202.7f)
                curveToRelative(83.3f, 19.2f, 145f, 88.3f, 145f, 170.7f)
                curveToRelative(0f, 39.6f, -14.3f, 76.2f, -38.4f, 105.6f)
                lineToRelative(35.6f, 67.2f)
                curveToRelative(4.9f, 9.3f, 3.2f, 20.7f, -4.2f, 28.2f)
                reflectiveCurveToRelative(-18.9f, 9.2f, -28.2f, 4.2f)
                lineTo(459.2f, 498f)
                curveToRelative(-23.1f, 9f, -48.5f, 14f, -75.2f, 14f)
                close()
            }
        }.build()
        return _Comments!!
    }

@Suppress("ObjectPropertyName")
private var _Comments: ImageVector? = null
