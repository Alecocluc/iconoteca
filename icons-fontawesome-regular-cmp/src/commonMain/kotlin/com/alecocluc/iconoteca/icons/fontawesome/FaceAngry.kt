package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceAngry: ImageVector
    get() {
        if (_FaceAngry != null) {
            return _FaceAngry!!
        }
        _FaceAngry = ImageVector.Builder(
            name = "FaceAngry",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                close()
                moveToRelative(0f, 464f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveToRelative(0f, -144f)
                curveToRelative(24.1f, 0f, 45.4f, 11.8f, 58.5f, 30f)
                curveToRelative(7.7f, 10.8f, 22.7f, 13.2f, 33.5f, 5.5f)
                reflectiveCurveToRelative(13.2f, -22.7f, 5.5f, -33.5f)
                curveToRelative(-21.7f, -30.2f, -57.3f, -50f, -97.5f, -50f)
                reflectiveCurveToRelative(-75.7f, 19.8f, -97.5f, 50f)
                curveToRelative(-7.7f, 10.8f, -5.3f, 25.8f, 5.5f, 33.5f)
                reflectiveCurveToRelative(25.8f, 5.3f, 33.5f, -5.5f)
                curveToRelative(13.1f, -18.2f, 34.4f, -30f, 58.5f, -30f)
                close()
                moveToRelative(-80f, -96f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -0.3f)
                lineToRelative(9.7f, 3.2f)
                curveToRelative(10.5f, 3.5f, 21.8f, -2.2f, 25.3f, -12.6f)
                reflectiveCurveToRelative(-2.2f, -21.8f, -12.6f, -25.3f)
                lineToRelative(-96f, -32f)
                curveToRelative(-10.5f, -3.5f, -21.8f, 2.2f, -25.3f, 12.6f)
                reflectiveCurveToRelative(2.2f, 21.8f, 12.6f, 25.3f)
                lineToRelative(28.9f, 9.6f)
                curveToRelative(-4.1f, 5.4f, -6.6f, 12.1f, -6.6f, 19.4f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                close()
                moveToRelative(192f, -32f)
                curveToRelative(0f, -7.3f, -2.4f, -14f, -6.6f, -19.4f)
                lineToRelative(28.9f, -9.6f)
                curveToRelative(10.5f, -3.5f, 16.1f, -14.8f, 12.6f, -25.3f)
                reflectiveCurveToRelative(-14.8f, -16.1f, -25.3f, -12.6f)
                lineToRelative(-96f, 32f)
                curveToRelative(-10.5f, 3.5f, -16.1f, 14.8f, -12.6f, 25.3f)
                reflectiveCurveToRelative(14.8f, 16.1f, 25.3f, 12.6f)
                lineToRelative(9.7f, -3.2f)
                lineToRelative(0f, 0.3f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                close()
            }
        }.build()
        return _FaceAngry!!
    }

@Suppress("ObjectPropertyName")
private var _FaceAngry: ImageVector? = null
