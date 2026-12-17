package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CheckCircle: ImageVector
    get() {
        if (_CheckCircle != null) {
            return _CheckCircle!!
        }
        _CheckCircle = ImageVector.Builder(
            name = "CheckCircle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, true, 0f, 512f)
                close()
                moveToRelative(0f, -464f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, false, 0f, -416f)
                close()
                moveToRelative(70.7f, 121.9f)
                curveToRelative(7.8f, -10.7f, 22.8f, -13.1f, 33.5f, -5.3f)
                curveToRelative(10.7f, 7.8f, 13.1f, 22.8f, 5.3f, 33.5f)
                lineTo(243.4f, 366.1f)
                curveToRelative(-4.1f, 5.7f, -10.5f, 9.3f, -17.5f, 9.8f)
                curveToRelative(-7f, 0.5f, -13.9f, -2f, -18.8f, -6.9f)
                lineToRelative(-55.9f, -55.9f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(36f, 36f)
                lineToRelative(105.6f, -145.2f)
                close()
            }
        }.build()
        return _CheckCircle!!
    }

@Suppress("ObjectPropertyName")
private var _CheckCircle: ImageVector? = null
