package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Baby: ImageVector
    get() {
        if (_Baby != null) {
            return _Baby!!
        }
        _Baby = ImageVector.Builder(
            name = "Baby",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 88f)
                arcToRelative(72f, 72f, 0f, true, true, 144f, 0f)
                arcToRelative(72f, 72f, 0f, true, true, -144f, 0f)
                close()
                moveTo(7.7f, 144.5f)
                curveToRelative(13f, -17.9f, 38f, -21.8f, 55.9f, -8.8f)
                lineTo(99.8f, 162f)
                curveToRelative(26.8f, 19.5f, 59.1f, 30f, 92.2f, 30f)
                reflectiveCurveToRelative(65.4f, -10.5f, 92.2f, -30f)
                lineToRelative(36.2f, -26.4f)
                curveToRelative(17.9f, -13f, 42.9f, -9f, 55.9f, 8.8f)
                reflectiveCurveToRelative(9f, 42.9f, -8.8f, 55.9f)
                lineToRelative(-36.2f, 26.4f)
                curveToRelative(-13.6f, 9.9f, -28.1f, 18.2f, -43.3f, 25f)
                lineToRelative(0f, 36.3f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -36.3f)
                curveToRelative(-15.2f, -6.7f, -29.7f, -15.1f, -43.3f, -25f)
                lineTo(16.5f, 200.3f)
                curveToRelative(-17.9f, -13f, -21.8f, -38f, -8.8f, -55.9f)
                close()
                moveTo(97.5f, 329.3f)
                lineToRelative(60.6f, 53f)
                lineToRelative(-26f, 37.2f)
                lineToRelative(24.3f, 24.3f)
                curveToRelative(15.6f, 15.6f, 15.6f, 40.9f, 0f, 56.6f)
                reflectiveCurveToRelative(-40.9f, 15.6f, -56.6f, 0f)
                lineToRelative(-48f, -48f)
                curveTo(38f, 438.6f, 36.1f, 417f, 47.2f, 401.1f)
                lineToRelative(50.2f, -71.8f)
                close()
                moveToRelative(128.5f, 53f)
                lineToRelative(60.6f, -53f)
                lineToRelative(50.2f, 71.8f)
                curveToRelative(11.1f, 15.9f, 9.2f, 37.5f, -4.5f, 51.2f)
                lineToRelative(-48f, 48f)
                curveToRelative(-15.6f, 15.6f, -40.9f, 15.6f, -56.6f, 0f)
                reflectiveCurveToRelative(-15.6f, -40.9f, 0f, -56.6f)
                lineToRelative(24.3f, -24.3f)
                lineToRelative(-26f, -37.2f)
                close()
            }
        }.build()
        return _Baby!!
    }

@Suppress("ObjectPropertyName")
private var _Baby: ImageVector? = null
