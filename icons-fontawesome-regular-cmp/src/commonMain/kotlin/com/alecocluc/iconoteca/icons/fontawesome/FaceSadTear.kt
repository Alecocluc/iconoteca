package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceSadTear: ImageVector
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
                moveTo(464f, 256f)
                curveToRelative(0f, -114.9f, -93.1f, -208f, -208f, -208f)
                reflectiveCurveTo(48f, 141.1f, 48f, 256f)
                curveToRelative(0f, 41.8f, 12.3f, 80.7f, 33.6f, 113.3f)
                curveToRelative(8.2f, 44.7f, 47.3f, 78.6f, 94.3f, 78.7f)
                curveToRelative(24.7f, 10.3f, 51.7f, 16f, 80.1f, 16f)
                curveToRelative(114.9f, 0f, 208f, -93.1f, 208f, -208f)
                close()
                moveTo(288f, 352f)
                curveToRelative(-5.5f, 0f, -10.9f, 0.6f, -16f, 1.8f)
                curveToRelative(0f, -0.6f, 0f, -1.2f, 0f, -1.8f)
                curveToRelative(0f, -16.2f, -4f, -31.5f, -11.1f, -44.9f)
                curveToRelative(8.7f, -2f, 17.8f, -3.1f, 27.1f, -3.1f)
                curveToRelative(40.2f, 0f, 75.7f, 19.8f, 97.5f, 50f)
                curveToRelative(7.7f, 10.8f, 5.3f, 25.8f, -5.5f, 33.5f)
                reflectiveCurveToRelative(-25.8f, 5.3f, -33.5f, -5.5f)
                curveToRelative(-13.1f, -18.2f, -34.4f, -30f, -58.5f, -30f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(176f, -80f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(128f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(185.4f, 276.8f)
                curveToRelative(6.5f, 7.8f, 12.6f, 16.1f, 18.3f, 24.6f)
                curveToRelative(9f, 13.4f, 20.3f, 30.2f, 20.3f, 47.4f)
                curveToRelative(0f, 28.3f, -21.5f, 51.2f, -48f, 51.2f)
                reflectiveCurveToRelative(-48f, -22.9f, -48f, -51.2f)
                curveToRelative(0f, -17.2f, 11.2f, -34f, 20.3f, -47.4f)
                curveToRelative(5.7f, -8.5f, 11.9f, -16.7f, 18.3f, -24.6f)
                curveToRelative(2.4f, -2.9f, 5.7f, -4.8f, 9.4f, -4.8f)
                reflectiveCurveToRelative(7f, 1.9f, 9.4f, 4.8f)
                close()
            }
        }.build()
        return _FaceSadTear!!
    }

@Suppress("ObjectPropertyName")
private var _FaceSadTear: ImageVector? = null
