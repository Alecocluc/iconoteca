package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonHarassing: ImageVector
    get() {
        if (_PersonHarassing != null) {
            return _PersonHarassing!!
        }
        _PersonHarassing = ImageVector.Builder(
            name = "PersonHarassing",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
                moveTo(59.4f, 304.5f)
                lineTo(88f, 256.9f)
                lineTo(88f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -244.7f)
                lineToRelative(47.4f, 57.1f)
                curveToRelative(11.3f, 13.6f, 31.5f, 15.5f, 45.1f, 4.2f)
                reflectiveCurveToRelative(15.5f, -31.5f, 4.2f, -45.1f)
                lineToRelative(-73.7f, -88.9f)
                curveToRelative(-18.2f, -22f, -45.3f, -34.7f, -73.9f, -34.7f)
                lineToRelative(-35.9f, 0f)
                curveToRelative(-33.7f, 0f, -64.9f, 17.7f, -82.3f, 46.6f)
                lineToRelative(-58.3f, 97f)
                curveToRelative(-9.1f, 15.1f, -4.2f, 34.8f, 10.9f, 43.9f)
                reflectiveCurveToRelative(34.8f, 4.2f, 43.9f, -10.9f)
                close()
                moveTo(480f, 240f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
                moveTo(464f, 344f)
                lineToRelative(0f, 58.7f)
                lineToRelative(-41.4f, -41.4f)
                curveToRelative(-7.3f, -7.3f, -17.6f, -10.6f, -27.8f, -9f)
                reflectiveCurveToRelative(-18.9f, 8.1f, -23.5f, 17.3f)
                lineToRelative(-48f, 96f)
                curveToRelative(-7.9f, 15.8f, -1.5f, 35f, 14.3f, 42.9f)
                reflectiveCurveToRelative(35f, 1.5f, 42.9f, -14.3f)
                lineToRelative(28.1f, -56.3f)
                lineToRelative(54.7f, 54.7f)
                curveToRelative(12.4f, 12.4f, 29.1f, 19.3f, 46.6f, 19.3f)
                curveToRelative(36.4f, 0f, 65.9f, -29.5f, 65.9f, -65.9f)
                lineTo(576f, 344f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                reflectiveCurveToRelative(-56f, 25.1f, -56f, 56f)
                close()
                moveTo(288f, 48f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(56f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineToRelative(-56f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
                moveToRelative(-0.8f, 49.7f)
                curveToRelative(-7.9f, -4f, -17.5f, -0.7f, -21.5f, 7.2f)
                reflectiveCurveToRelative(-0.7f, 17.5f, 7.2f, 21.5f)
                lineToRelative(48f, 24f)
                curveToRelative(7.9f, 4f, 17.5f, 0.7f, 21.5f, -7.2f)
                reflectiveCurveToRelative(0.7f, -17.5f, -7.2f, -21.5f)
                lineToRelative(-48f, -24f)
                close()
            }
        }.build()
        return _PersonHarassing!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHarassing: ImageVector? = null
