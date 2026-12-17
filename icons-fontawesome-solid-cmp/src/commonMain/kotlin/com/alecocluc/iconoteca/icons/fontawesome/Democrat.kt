package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Democrat: ImageVector
    get() {
        if (_Democrat != null) {
            return _Democrat!!
        }
        _Democrat = ImageVector.Builder(
            name = "Democrat",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveToRelative(0f, -8.9f, 3.8f, -20.9f, 6.2f, -27.3f)
                curveToRelative(1f, -2.8f, 3.8f, -4.7f, 6.8f, -4.7f)
                curveToRelative(1.9f, 0f, 3.8f, 0.7f, 5.2f, 2.1f)
                lineTo(128f, 45.7f)
                lineTo(173.8f, 2.1f)
                curveToRelative(1.4f, -1.3f, 3.2f, -2.1f, 5.2f, -2.1f)
                curveToRelative(3f, 0f, 5.8f, 1.8f, 6.8f, 4.7f)
                curveToRelative(2.4f, 6.5f, 6.2f, 18.4f, 6.2f, 27.3f)
                curveToRelative(0f, 26.5f, -21.9f, 42f, -29.5f, 46.6f)
                lineToRelative(76.2f, 72.6f)
                curveToRelative(6f, 5.7f, 13.9f, 8.8f, 22.1f, 8.8f)
                lineToRelative(219.2f, 0f)
                lineToRelative(32f, 0f)
                curveToRelative(40.3f, 0f, 78.2f, 19f, 102.4f, 51.2f)
                lineToRelative(19.2f, 25.6f)
                curveToRelative(10.6f, 14.1f, 7.7f, 34.2f, -6.4f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.7f, -44.8f, -6.4f)
                lineToRelative(-19.2f, -25.6f)
                curveToRelative(-5.3f, -7f, -11.8f, -12.8f, -19.2f, -17f)
                lineToRelative(0f, 87.4f)
                lineToRelative(-352f, 0f)
                lineToRelative(-40.4f, -94.3f)
                curveToRelative(-3.9f, -9.2f, -15.3f, -12.6f, -23.6f, -7f)
                lineToRelative(-42.1f, 28f)
                curveToRelative(-9.1f, 6.1f, -19.7f, 9.3f, -30.7f, 9.3f)
                lineToRelative(-2f, 0f)
                curveTo(23.9f, 256f, 0f, 232.1f, 0f, 202.7f)
                curveTo(0f, 190.6f, 4.1f, 178.9f, 11.7f, 169.4f)
                lineTo(87.6f, 74.6f)
                curveTo(78.1f, 67.4f, 64f, 53.2f, 64f, 32f)
                close()
                moveTo(544f, 352f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(-160f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(352f, 0f)
                close()
                moveTo(256f, 280f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(248f, -24f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(368f, 280f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _Democrat!!
    }

@Suppress("ObjectPropertyName")
private var _Democrat: ImageVector? = null
