package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.DribbbleSquare: ImageVector
    get() {
        if (_DribbbleSquare != null) {
            return _DribbbleSquare!!
        }
        _DribbbleSquare = ImageVector.Builder(
            name = "DribbbleSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165.9f, 132.5f)
                curveToRelative(-38.3f, 18f, -66.8f, 53.3f, -75.7f, 95.7f)
                curveToRelative(6.1f, 0.1f, 62.4f, 0.3f, 126.4f, -16.7f)
                curveToRelative(-22.7f, -40.2f, -47.1f, -74.1f, -50.7f, -79f)
                close()
                moveToRelative(26.1f, -9.1f)
                curveToRelative(3.8f, 5.1f, 28.6f, 38.9f, 51f, 80f)
                curveToRelative(48.6f, -18.3f, 69.1f, -45.9f, 71.6f, -49.4f)
                curveToRelative(-33.6f, -29.8f, -79.3f, -41.1f, -122.6f, -30.6f)
                close()
                moveTo(277.4f, 382f)
                curveToRelative(-2f, -12f, -10f, -53.8f, -29.2f, -103.6f)
                curveToRelative(-55.1f, 18.8f, -93.8f, 56.4f, -108.1f, 85.6f)
                curveToRelative(40.5f, 31.6f, 93.3f, 36.7f, 137.3f, 18f)
                close()
                moveTo(227.8f, 232.6f)
                curveTo(159.6f, 253f, 93.4f, 252.2f, 87.4f, 252f)
                lineToRelative(0f, 4.2f)
                curveToRelative(0f, 35.1f, 13.3f, 67.1f, 35.1f, 91.4f)
                curveToRelative(22.2f, -37.9f, 67.1f, -77.9f, 116.5f, -91.8f)
                curveToRelative(-3.4f, -7.8f, -7.2f, -15.5f, -11.1f, -23.2f)
                lineToRelative(-0.1f, 0f)
                close()
                moveToRelative(72.5f, 136.9f)
                curveToRelative(30.7f, -20.7f, 52.5f, -53.6f, 58.6f, -91.6f)
                curveToRelative(-4.6f, -1.5f, -42.3f, -12.7f, -85.1f, -5.8f)
                curveToRelative(17.9f, 49.1f, 25.1f, 89.1f, 26.5f, 97.4f)
                close()
                moveToRelative(-34.8f, -119f)
                curveToRelative(45.5f, -5.7f, 90.7f, 3.4f, 95.2f, 4.4f)
                curveToRelative(-0.3f, -32.3f, -11.8f, -61.9f, -30.9f, -85.1f)
                curveToRelative(-2.9f, 3.9f, -25.8f, 33.2f, -76.3f, 53.9f)
                curveToRelative(4.8f, 9.8f, 8.3f, 17.8f, 12f, 26.8f)
                close()
                moveTo(384f, 32f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                close()
                moveTo(224f, 96f)
                arcToRelative(160f, 160f, 0f, true, true, 0f, 320f)
                arcToRelative(160f, 160f, 0f, true, true, 0f, -320f)
                close()
            }
        }.build()
        return _DribbbleSquare!!
    }

@Suppress("ObjectPropertyName")
private var _DribbbleSquare: ImageVector? = null
