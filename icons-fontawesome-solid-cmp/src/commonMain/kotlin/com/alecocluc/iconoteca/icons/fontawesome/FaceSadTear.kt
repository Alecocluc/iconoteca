package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceSadTear: ImageVector
    get() {
        if (_FaceSadTear != null) {
            return _FaceSadTear!!
        }
        _FaceSadTear = ImageVector.Builder(
            name = "FaceSadTear",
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
                moveToRelative(271f, 98f)
                curveToRelative(5.5f, -1.3f, 11.1f, -2f, 17f, -2f)
                curveToRelative(24.1f, 0f, 45.4f, 11.8f, 58.5f, 30f)
                curveToRelative(7.7f, 10.8f, 22.7f, 13.2f, 33.5f, 5.5f)
                reflectiveCurveToRelative(13.2f, -22.7f, 5.5f, -33.5f)
                curveToRelative(-21.7f, -30.2f, -57.3f, -50f, -97.5f, -50f)
                curveToRelative(-12.5f, 0f, -24.6f, 1.9f, -35.9f, 5.5f)
                curveToRelative(9.8f, 12.7f, 16.5f, 27.9f, 18.9f, 44.6f)
                close()
                moveTo(176f, 240f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(192f, -32f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(185.4f, 292.8f)
                curveToRelative(-2.4f, -2.9f, -5.7f, -4.8f, -9.4f, -4.8f)
                reflectiveCurveToRelative(-7f, 1.9f, -9.4f, 4.8f)
                curveToRelative(-6.5f, 7.8f, -12.6f, 16.1f, -18.3f, 24.6f)
                curveToRelative(-9f, 13.4f, -20.3f, 30.2f, -20.3f, 47.4f)
                curveToRelative(0f, 28.3f, 21.5f, 51.2f, 48f, 51.2f)
                reflectiveCurveToRelative(48f, -22.9f, 48f, -51.2f)
                curveToRelative(0f, -17.2f, -11.2f, -34f, -20.3f, -47.4f)
                curveToRelative(-5.7f, -8.5f, -11.9f, -16.7f, -18.3f, -24.6f)
                close()
            }
        }.build()
        return _FaceSadTear!!
    }

@Suppress("ObjectPropertyName")
private var _FaceSadTear: ImageVector? = null
