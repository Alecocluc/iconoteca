package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SortAlphaDown: ImageVector
    get() {
        if (_SortAlphaDown != null) {
            return _SortAlphaDown!!
        }
        _SortAlphaDown = ImageVector.Builder(
            name = "SortAlphaDown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.6f, 390.6f)
                lineToRelative(-80f, 80f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-80f, -80f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineTo(96f, 370.7f)
                lineTo(96f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 306.7f)
                lineToRelative(25.4f, -25.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                close()
                moveToRelative(182f, -340.9f)
                curveToRelative(50.7f, 101.3f, 77.3f, 154.7f, 80f, 160f)
                curveToRelative(7.9f, 15.8f, 1.5f, 35f, -14.3f, 42.9f)
                reflectiveCurveToRelative(-35f, 1.5f, -42.9f, -14.3f)
                lineToRelative(-7.2f, -14.3f)
                lineToRelative(-88.4f, 0f)
                lineToRelative(-7.2f, 14.3f)
                curveToRelative(-7.9f, 15.8f, -27.1f, 22.2f, -42.9f, 14.3f)
                reflectiveCurveToRelative(-22.2f, -27.1f, -14.3f, -42.9f)
                curveToRelative(2.7f, -5.3f, 29.3f, -58.7f, 80f, -160f)
                curveToRelative(5.4f, -10.8f, 16.5f, -17.7f, 28.6f, -17.7f)
                reflectiveCurveToRelative(23.2f, 6.8f, 28.6f, 17.7f)
                close()
                moveTo(384f, 135.6f)
                lineToRelative(-20.2f, 40.4f)
                lineToRelative(40.4f, 0f)
                lineToRelative(-20.2f, -40.4f)
                close()
                moveTo(288f, 320f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(128f, 0f)
                curveToRelative(12.9f, 0f, 24.6f, 7.8f, 29.6f, 19.8f)
                reflectiveCurveToRelative(2.2f, 25.7f, -6.9f, 34.9f)
                lineTo(397.3f, 416f)
                lineTo(448f, 416f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-128f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, -7.8f, -29.6f, -19.8f)
                reflectiveCurveToRelative(-2.2f, -25.7f, 6.9f, -34.9f)
                lineToRelative(73.4f, -73.4f)
                lineToRelative(-50.7f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _SortAlphaDown!!
    }

@Suppress("ObjectPropertyName")
private var _SortAlphaDown: ImageVector? = null
