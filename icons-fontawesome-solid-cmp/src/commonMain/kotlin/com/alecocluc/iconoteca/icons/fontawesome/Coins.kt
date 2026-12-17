package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Coins: ImageVector
    get() {
        if (_Coins != null) {
            return _Coins!!
        }
        _Coins = ImageVector.Builder(
            name = "Coins",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 96f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -44.2f, 86f, -80f, 192f, -80f)
                reflectiveCurveTo(512f, 35.8f, 512f, 80f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 30.6f, -41.3f, 57.2f, -102f, 70.7f)
                curveToRelative(-2.4f, -2.8f, -4.9f, -5.5f, -7.4f, -8f)
                curveToRelative(-15.5f, -15.3f, -35.5f, -26.9f, -56.4f, -35.5f)
                curveToRelative(-41.9f, -17.5f, -96.5f, -27.1f, -154.2f, -27.1f)
                curveToRelative(-21.9f, 0f, -43.3f, 1.4f, -63.8f, 4.1f)
                curveToRelative(-0.2f, -1.3f, -0.2f, -2.7f, -0.2f, -4.1f)
                close()
                moveTo(432f, 353f)
                lineToRelative(0f, -46.2f)
                curveToRelative(15.1f, -3.9f, 29.3f, -8.5f, 42.2f, -13.9f)
                curveToRelative(13.2f, -5.5f, 26.1f, -12.2f, 37.8f, -20.3f)
                lineToRelative(0f, 15.4f)
                curveToRelative(0f, 26.8f, -31.5f, 50.5f, -80f, 65f)
                close()
                moveToRelative(0f, -96f)
                lineToRelative(0f, -33f)
                curveToRelative(0f, -4.5f, -0.4f, -8.8f, -1f, -13f)
                curveToRelative(15.5f, -3.9f, 30f, -8.6f, 43.2f, -14.2f)
                reflectiveCurveToRelative(26.1f, -12.2f, 37.8f, -20.3f)
                lineToRelative(0f, 15.4f)
                curveToRelative(0f, 26.8f, -31.5f, 50.5f, -80f, 65f)
                close()
                moveTo(0f, 240f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -44.2f, 86f, -80f, 192f, -80f)
                reflectiveCurveToRelative(192f, 35.8f, 192f, 80f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 44.2f, -86f, 80f, -192f, 80f)
                reflectiveCurveTo(0f, 284.2f, 0f, 240f)
                close()
                moveToRelative(384f, 96f)
                curveToRelative(0f, 44.2f, -86f, 80f, -192f, 80f)
                reflectiveCurveTo(0f, 380.2f, 0f, 336f)
                lineToRelative(0f, -15.4f)
                curveToRelative(11.6f, 8.1f, 24.5f, 14.7f, 37.8f, 20.3f)
                curveToRelative(41.9f, 17.5f, 96.5f, 27.1f, 154.2f, 27.1f)
                reflectiveCurveToRelative(112.3f, -9.7f, 154.2f, -27.1f)
                curveToRelative(13.2f, -5.5f, 26.1f, -12.2f, 37.8f, -20.3f)
                lineToRelative(0f, 15.4f)
                close()
                moveToRelative(0f, 80.6f)
                lineToRelative(0f, 15.4f)
                curveToRelative(0f, 44.2f, -86f, 80f, -192f, 80f)
                reflectiveCurveTo(0f, 476.2f, 0f, 432f)
                lineToRelative(0f, -15.4f)
                curveToRelative(11.6f, 8.1f, 24.5f, 14.7f, 37.8f, 20.3f)
                curveToRelative(41.9f, 17.5f, 96.5f, 27.1f, 154.2f, 27.1f)
                reflectiveCurveToRelative(112.3f, -9.7f, 154.2f, -27.1f)
                curveToRelative(13.2f, -5.5f, 26.1f, -12.2f, 37.8f, -20.3f)
                close()
            }
        }.build()
        return _Coins!!
    }

@Suppress("ObjectPropertyName")
private var _Coins: ImageVector? = null
