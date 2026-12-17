package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceRollingEyes: ImageVector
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
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(192f, 352f)
                lineToRelative(128f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-128f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(32f, -128f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                reflectiveCurveToRelative(-64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -26f, 15.5f, -48.4f, 37.8f, -58.4f)
                curveToRelative(-3.7f, 5.2f, -5.8f, 11.6f, -5.8f, 18.4f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -6.9f, -2.2f, -13.2f, -5.8f, -18.4f)
                curveToRelative(22.3f, 10f, 37.8f, 32.4f, 37.8f, 58.4f)
                close()
                moveToRelative(128f, 64f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -26f, 15.5f, -48.4f, 37.8f, -58.4f)
                curveToRelative(-3.7f, 5.2f, -5.8f, 11.6f, -5.8f, 18.4f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -6.9f, -2.2f, -13.2f, -5.8f, -18.4f)
                curveToRelative(22.3f, 10f, 37.8f, 32.4f, 37.8f, 58.4f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                close()
            }
        }.build()
        return _FaceRollingEyes!!
    }

@Suppress("ObjectPropertyName")
private var _FaceRollingEyes: ImageVector? = null
