package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BellSlash: ImageVector
    get() {
        if (_BellSlash != null) {
            return _BellSlash!!
        }
        _BellSlash = ImageVector.Builder(
            name = "BellSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-87.5f, -87.5f)
                curveToRelative(17.2f, -2.4f, 30.5f, -17.3f, 30.5f, -35.2f)
                curveToRelative(0f, -8.1f, -2.7f, -15.9f, -7.8f, -22.2f)
                lineToRelative(-9.8f, -12.2f)
                curveTo(464.4f, 308.5f, 448f, 261.8f, 448f, 213.7f)
                lineToRelative(0f, -21.7f)
                curveToRelative(0f, -77.4f, -55f, -142f, -128f, -156.8f)
                lineToRelative(0f, -3.2f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 3.2f)
                curveToRelative(-38.6f, 7.8f, -72.2f, 29.6f, -95.2f, 59.7f)
                lineTo(41f, -24.9f)
                close()
                moveToRelative(87f, 238.5f)
                curveToRelative(0f, 48.1f, -16.4f, 94.8f, -46.4f, 132.4f)
                lineToRelative(-9.8f, 12.2f)
                curveToRelative(-5f, 6.3f, -7.8f, 14.1f, -7.8f, 22.2f)
                curveToRelative(0f, 19.6f, 15.9f, 35.5f, 35.5f, 35.5f)
                lineToRelative(235.3f, 0f)
                lineToRelative(-206.9f, -206.9f)
                lineToRelative(0f, 4.5f)
                close()
                moveTo(288f, 512f)
                curveToRelative(29.8f, 0f, 54.9f, -20.4f, 62f, -48f)
                lineToRelative(-124f, 0f)
                curveToRelative(7.1f, 27.6f, 32.2f, 48f, 62f, 48f)
                close()
            }
        }.build()
        return _BellSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BellSlash: ImageVector? = null
