package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleRadiation: ImageVector
    get() {
        if (_CircleRadiation != null) {
            return _CircleRadiation!!
        }
        _CircleRadiation = ImageVector.Builder(
            name = "CircleRadiation",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(80f, 0f)
                lineToRelative(64.3f, 0f)
                curveToRelative(8.7f, 0f, 15.7f, -7.1f, 17.3f, -15.6f)
                curveToRelative(4.4f, -24.4f, 18.1f, -45.5f, 37.2f, -59.7f)
                curveToRelative(7.4f, -5.5f, 10.6f, -15.6f, 6f, -23.6f)
                lineToRelative(-32.5f, -56.3f)
                curveToRelative(-4.3f, -7.5f, -13.9f, -10.3f, -21.2f, -5.5f)
                curveToRelative(-48.2f, 31.5f, -81.3f, 84.2f, -86.3f, 144.8f)
                curveToRelative(-0.7f, 8.8f, 6.5f, 16f, 15.3f, 16f)
                close()
                moveToRelative(137.9f, 89.8f)
                curveToRelative(-8.5f, -3.7f, -18.8f, -1.4f, -23.5f, 6.6f)
                lineToRelative(-31f, 53.8f)
                curveToRelative(-4.3f, 7.5f, -1.9f, 17.2f, 5.8f, 21.1f)
                curveToRelative(26.1f, 13.2f, 55.5f, 20.7f, 86.8f, 20.7f)
                reflectiveCurveToRelative(60.7f, -7.5f, 86.8f, -20.7f)
                curveToRelative(7.7f, -3.9f, 10.1f, -13.6f, 5.8f, -21.1f)
                lineToRelative(-31f, -53.8f)
                curveToRelative(-4.6f, -8f, -15f, -10.3f, -23.5f, -6.6f)
                curveToRelative(-11.7f, 5f, -24.5f, 7.8f, -38.1f, 7.8f)
                reflectiveCurveToRelative(-26.4f, -2.8f, -38.1f, -7.8f)
                close()
                moveTo(350.4f, 240.4f)
                curveToRelative(1.6f, 8.6f, 8.5f, 15.6f, 17.3f, 15.6f)
                lineToRelative(64.3f, 0f)
                curveToRelative(8.8f, 0f, 16.1f, -7.2f, 15.3f, -16f)
                curveToRelative(-5f, -60.6f, -38.1f, -113.2f, -86.3f, -144.8f)
                curveToRelative(-7.3f, -4.8f, -16.8f, -2f, -21.2f, 5.5f)
                lineTo(307.3f, 157f)
                curveToRelative(-4.6f, 8f, -1.4f, 18.1f, 6f, 23.6f)
                curveToRelative(19.1f, 14.2f, 32.7f, 35.4f, 37.2f, 59.7f)
                close()
                moveTo(256f, 305.7f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
            }
        }.build()
        return _CircleRadiation!!
    }

@Suppress("ObjectPropertyName")
private var _CircleRadiation: ImageVector? = null
