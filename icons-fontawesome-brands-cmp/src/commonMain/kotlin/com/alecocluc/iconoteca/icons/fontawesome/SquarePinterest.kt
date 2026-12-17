package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquarePinterest: ImageVector
    get() {
        if (_SquarePinterest != null) {
            return _SquarePinterest!!
        }
        _SquarePinterest = ImageVector.Builder(
            name = "SquarePinterest",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(72.6f, 0f)
                lineToRelative(-2.2f, -0.8f)
                curveToRelative(-5.4f, -48.1f, -3.1f, -57.5f, 15.7f, -134.7f)
                curveToRelative(3.9f, -16f, 8.5f, -35f, 13.9f, -57.9f)
                curveToRelative(0f, 0f, -7.3f, -14.8f, -7.3f, -36.5f)
                curveToRelative(0f, -70.7f, 75.5f, -78f, 75.5f, -25f)
                curveToRelative(0f, 13.5f, -5.4f, 31.1f, -11.2f, 49.8f)
                curveToRelative(-3.3f, 10.6f, -6.6f, 21.5f, -9.1f, 32f)
                curveToRelative(-5.7f, 24.5f, 12.3f, 44.4f, 36.4f, 44.4f)
                curveToRelative(43.7f, 0f, 77.2f, -46f, 77.2f, -112.4f)
                curveToRelative(0f, -58.8f, -42.3f, -99.9f, -102.6f, -99.9f)
                curveToRelative(-69.9f, 0f, -110.9f, 52.4f, -110.9f, 106.6f)
                curveToRelative(0f, 21.1f, 8.2f, 43.7f, 18.3f, 56f)
                curveToRelative(2f, 2.4f, 2.3f, 4.5f, 1.7f, 7f)
                curveToRelative(-1.1f, 4.7f, -3.1f, 12.9f, -4.7f, 19.2f)
                curveToRelative(-1f, 4f, -1.8f, 7.3f, -2.1f, 8.6f)
                curveToRelative(-1.1f, 4.5f, -3.5f, 5.5f, -8.2f, 3.3f)
                curveToRelative(-30.6f, -14.3f, -49.8f, -59.1f, -49.8f, -95.1f)
                curveToRelative(0f, -77.5f, 56.2f, -148.6f, 162.2f, -148.6f)
                curveToRelative(85.2f, 0f, 151.4f, 60.7f, 151.4f, 141.8f)
                curveToRelative(0f, 84.6f, -53.3f, 152.7f, -127.4f, 152.7f)
                curveToRelative(-24.9f, 0f, -48.3f, -12.9f, -56.3f, -28.2f)
                curveToRelative(0f, 0f, -12.3f, 46.9f, -15.3f, 58.4f)
                curveToRelative(-5f, 19.3f, -17.6f, 42.9f, -27.4f, 59.3f)
                lineTo(384f, 480f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                close()
            }
        }.build()
        return _SquarePinterest!!
    }

@Suppress("ObjectPropertyName")
private var _SquarePinterest: ImageVector? = null
