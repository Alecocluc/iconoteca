package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Anchor: ImageVector
    get() {
        if (_Anchor != null) {
            return _Anchor!!
        }
        _Anchor = ImageVector.Builder(
            name = "Anchor",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveTo(192f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                curveToRelative(0f, 41.8f, -26.7f, 77.4f, -64f, 90.5f)
                lineToRelative(0f, 257.9f)
                curveToRelative(62.9f, -14.3f, 110.2f, -69.7f, 111.9f, -136.5f)
                lineToRelative(-16.1f, 14.1f)
                curveToRelative(-10f, 8.7f, -25.1f, 7.7f, -33.9f, -2.3f)
                reflectiveCurveToRelative(-7.7f, -25.1f, 2.3f, -33.9f)
                lineToRelative(64f, -56f)
                curveToRelative(9f, -7.9f, 22.6f, -7.9f, 31.6f, 0f)
                lineToRelative(64f, 56f)
                curveToRelative(10f, 8.7f, 11f, 23.9f, 2.3f, 33.9f)
                reflectiveCurveToRelative(-23.9f, 11f, -33.9f, 2.3f)
                lineTo(496f, 307.9f)
                curveTo(493.9f, 421f, 401.6f, 512f, 288f, 512f)
                reflectiveCurveTo(82.1f, 421f, 80f, 307.9f)
                lineTo(63.8f, 322.1f)
                curveToRelative(-10f, 8.7f, -25.1f, 7.7f, -33.9f, -2.3f)
                reflectiveCurveToRelative(-7.7f, -25.1f, 2.3f, -33.9f)
                lineToRelative(64f, -56f)
                curveToRelative(9f, -7.9f, 22.6f, -7.9f, 31.6f, 0f)
                lineToRelative(64f, 56f)
                curveToRelative(10f, 8.7f, 11f, 23.9f, 2.3f, 33.9f)
                reflectiveCurveToRelative(-23.9f, 11f, -33.9f, 2.3f)
                lineToRelative(-16.1f, -14.1f)
                curveToRelative(1.8f, 66.8f, 49.1f, 122.2f, 111.9f, 136.5f)
                lineToRelative(0f, -257.9f)
                curveToRelative(-37.3f, -13.2f, -64f, -48.7f, -64f, -90.5f)
                close()
            }
        }.build()
        return _Anchor!!
    }

@Suppress("ObjectPropertyName")
private var _Anchor: ImageVector? = null
