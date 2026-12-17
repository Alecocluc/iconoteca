package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandsBubbles: ImageVector
    get() {
        if (_HandsBubbles != null) {
            return _HandsBubbles!!
        }
        _HandsBubbles = ImageVector.Builder(
            name = "HandsBubbles",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(96f, 128f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveTo(128f, 464f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
                moveTo(0f, 160f)
                lineToRelative(0.1f, 72.6f)
                curveToRelative(0f, 44.8f, 17.6f, 87.1f, 47.9f, 118.4f)
                curveToRelative(0.3f, -77f, 40.1f, -148.4f, 105.4f, -189.3f)
                lineToRelative(1.9f, -1.2f)
                curveToRelative(-2.5f, -3.7f, -2.8f, -8.6f, -0.4f, -12.7f)
                lineToRelative(62f, -107.4f)
                curveToRelative(6.6f, -11.5f, 2.7f, -26.2f, -8.8f, -32.8f)
                reflectiveCurveTo(182f, 5f, 175.4f, 16.5f)
                lineToRelative(-68f, 117.8f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(-43.3f, 75f)
                lineToRelative(0f, -49.3f)
                curveToRelative(0f, -17.7f, -14.4f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 142.4f, 0f, 160f)
                close()
                moveToRelative(213.6f, -35.9f)
                curveToRelative(14.1f, -8.8f, 29.8f, -12.7f, 45.2f, -12.1f)
                lineToRelative(36.5f, -63.3f)
                curveToRelative(6.6f, -11.5f, 2.7f, -26.2f, -8.8f, -32.8f)
                reflectiveCurveToRelative(-26.2f, -2.7f, -32.8f, 8.8f)
                lineToRelative(-67.1f, 116.2f)
                lineToRelative(27f, -16.9f)
                close()
                moveToRelative(86.5f, -35.7f)
                lineToRelative(-16.4f, 28.4f)
                curveToRelative(15.1f, 5.5f, 28.6f, 15.6f, 38.3f, 29.7f)
                lineToRelative(19.7f, -34.2f)
                curveToRelative(6.6f, -11.5f, 2.7f, -26.2f, -8.8f, -32.8f)
                reflectiveCurveToRelative(-26.2f, -2.7f, -32.8f, 8.8f)
                close()
                moveToRelative(46.4f, 63.7f)
                lineToRelative(-12.5f, 21.7f)
                curveToRelative(2f, 8.6f, 2.5f, 17.5f, 1.7f, 26.1f)
                lineToRelative(4.3f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(34.4f, 0f)
                lineToRelative(13.7f, -23.8f)
                curveToRelative(6.6f, -11.5f, 2.7f, -26.2f, -8.8f, -32.8f)
                reflectiveCurveToRelative(-26.2f, -2.7f, -32.8f, 8.8f)
                close()
                moveTo(283.1f, 175f)
                curveToRelative(-9.4f, -15f, -29.1f, -19.5f, -44.1f, -10.2f)
                lineToRelative(-60.2f, 37.6f)
                curveTo(127.3f, 234.7f, 96f, 291.2f, 96f, 352f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 8.9f, 0.8f, 17.6f, 2.2f, 26.1f)
                curveToRelative(35.4f, 8.2f, 61.8f, 40f, 61.8f, 77.9f)
                curveToRelative(0f, 6.3f, -0.7f, 12.5f, -2.1f, 18.4f)
                curveToRelative(25.2f, 18.6f, 56.4f, 29.6f, 90.1f, 29.6f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-92f, 0f)
                curveToRelative(-6.6f, 0f, -12f, -5.4f, -12f, -12f)
                reflectiveCurveToRelative(5.4f, -12f, 12f, -12f)
                lineToRelative(124f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-124f, 0f)
                curveToRelative(-6.6f, 0f, -12f, -5.4f, -12f, -12f)
                reflectiveCurveToRelative(5.4f, -12f, 12f, -12f)
                lineToRelative(156f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-156f, 0f)
                curveToRelative(-6.6f, 0f, -12f, -5.4f, -12f, -12f)
                reflectiveCurveToRelative(5.4f, -12f, 12f, -12f)
                lineToRelative(124f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-136f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(-93.2f, 0f)
                lineToRelative(46.2f, -28.9f)
                curveToRelative(15f, -9.4f, 19.5f, -29.1f, 10.2f, -44.1f)
                close()
            }
        }.build()
        return _HandsBubbles!!
    }

@Suppress("ObjectPropertyName")
private var _HandsBubbles: ImageVector? = null
