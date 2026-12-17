package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShopLock: ImageVector
    get() {
        if (_ShopLock != null) {
            return _ShopLock!!
        }
        _ShopLock = ImageVector.Builder(
            name = "ShopLock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 181.1f)
                lineTo(78.3f, 67.4f)
                curveTo(89.2f, 45.7f, 111.3f, 32f, 135.6f, 32f)
                lineToRelative(304.9f, 0f)
                curveToRelative(24.2f, 0f, 46.4f, 13.7f, 57.2f, 35.4f)
                lineToRelative(55.6f, 111.1f)
                curveToRelative(-8.2f, -1.6f, -16.6f, -2.5f, -25.2f, -2.5f)
                curveToRelative(-53.7f, 0f, -99.7f, 33.1f, -118.7f, 80f)
                lineToRelative(-57.3f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-192f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -176.1f)
                curveToRelative(-26.8f, -1.9f, -48f, -24.3f, -48f, -51.6f)
                curveToRelative(0f, -8f, 1.9f, -16f, 5.5f, -23.2f)
                close()
                moveTo(128f, 256f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(128f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -112f)
                lineToRelative(-160f, 0f)
                close()
                moveToRelative(432f, 48.1f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 47.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -47.9f)
                close()
                moveTo(416f, 400f)
                curveToRelative(0f, -20.9f, 13.4f, -38.7f, 32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(18.6f, 6.6f, 32f, 24.4f, 32f, 45.3f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-128f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                close()
            }
        }.build()
        return _ShopLock!!
    }

@Suppress("ObjectPropertyName")
private var _ShopLock: ImageVector? = null
