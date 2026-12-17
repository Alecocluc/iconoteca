package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bell: ImageVector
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
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 3.2f)
                curveTo(119f, 50f, 64f, 114.6f, 64f, 192f)
                lineToRelative(0f, 21.7f)
                curveToRelative(0f, 48.1f, -16.4f, 94.8f, -46.4f, 132.4f)
                lineTo(7.8f, 358.3f)
                curveTo(2.7f, 364.6f, 0f, 372.4f, 0f, 380.5f)
                curveTo(0f, 400.1f, 15.9f, 416f, 35.5f, 416f)
                lineToRelative(376.9f, 0f)
                curveToRelative(19.6f, 0f, 35.5f, -15.9f, 35.5f, -35.5f)
                curveToRelative(0f, -8.1f, -2.7f, -15.9f, -7.8f, -22.2f)
                lineToRelative(-9.8f, -12.2f)
                curveTo(400.4f, 308.5f, 384f, 261.8f, 384f, 213.7f)
                lineToRelative(0f, -21.7f)
                curveToRelative(0f, -77.4f, -55f, -142f, -128f, -156.8f)
                lineToRelative(0f, -3.2f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(162f, 464f)
                curveToRelative(7.1f, 27.6f, 32.2f, 48f, 62f, 48f)
                reflectiveCurveToRelative(54.9f, -20.4f, 62f, -48f)
                lineToRelative(-124f, 0f)
                close()
            }
        }.build()
        return _Bell!!
    }

@Suppress("ObjectPropertyName")
private var _Bell: ImageVector? = null
