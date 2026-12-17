package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceRollingEyes: ImageVector
    get() {
        if (_FaceRollingEyes != null) {
            return _FaceRollingEyes!!
        }
        _FaceRollingEyes = ImageVector.Builder(
            name = "FaceRollingEyes",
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
                moveTo(176f, 376f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-112f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveTo(160f, 264f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                curveToRelative(0f, -9.5f, 3.3f, -18.1f, 8.8f, -25f)
                curveToRelative(3.2f, 14.3f, 16f, 25f, 31.2f, 25f)
                reflectiveCurveToRelative(28f, -10.7f, 31.2f, -25f)
                curveToRelative(5.5f, 6.8f, 8.8f, 15.5f, 8.8f, 25f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(192f, -40f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                curveToRelative(0f, -9.5f, 3.3f, -18.1f, 8.8f, -25f)
                curveToRelative(3.2f, 14.3f, 16f, 25f, 31.2f, 25f)
                reflectiveCurveToRelative(28f, -10.7f, 31.2f, -25f)
                curveToRelative(5.5f, 6.8f, 8.8f, 15.5f, 8.8f, 25f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
            }
        }.build()
        return _FaceRollingEyes!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRollingEyes: ImageVector? = null
