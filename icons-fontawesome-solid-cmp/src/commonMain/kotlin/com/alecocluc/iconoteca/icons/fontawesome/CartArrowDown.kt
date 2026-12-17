package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CartArrowDown: ImageVector
    get() {
        if (_CartArrowDown != null) {
            return _CartArrowDown!!
        }
        _CartArrowDown = ImageVector.Builder(
            name = "CartArrowDown",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8f)
                curveTo(0f, -5.3f, 10.7f, -16f, 24f, -16f)
                lineToRelative(45.3f, 0f)
                curveToRelative(27.1f, 0f, 50.3f, 19.4f, 55.1f, 46f)
                lineToRelative(0.4f, 2f)
                lineToRelative(187.2f, 0f)
                lineToRelative(0f, 102.1f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(72f, -72f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-31f, 31f)
                lineToRelative(0f, -102.1f)
                lineToRelative(177.4f, 0f)
                curveToRelative(20f, 0f, 35.1f, 18.2f, 31.4f, 37.9f)
                lineTo(537.8f, 235.8f)
                curveToRelative(-5.7f, 30.3f, -32.1f, 52.2f, -62.9f, 52.2f)
                lineToRelative(-303.6f, 0f)
                lineToRelative(5.1f, 28.3f)
                curveToRelative(2.1f, 11.4f, 12f, 19.7f, 23.6f, 19.7f)
                lineTo(456f, 336f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-255.9f, 0f)
                curveToRelative(-34.8f, 0f, -64.6f, -24.9f, -70.8f, -59.1f)
                lineTo(77.2f, 38.6f)
                curveToRelative(-0.7f, -3.8f, -4f, -6.6f, -7.9f, -6.6f)
                lineTo(24f, 32f)
                curveTo(10.7f, 32f, 0f, 21.3f, 0f, 8f)
                close()
                moveTo(160f, 464f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveToRelative(224f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
            }
        }.build()
        return _CartArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _CartArrowDown: ImageVector? = null
