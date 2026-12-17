package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Shrimp: ImageVector
    get() {
        if (_Shrimp != null) {
            return _Shrimp!!
        }
        _Shrimp = ImageVector.Builder(
            name = "Shrimp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 32f)
                curveTo(32.2f, 32f, 0f, 64.2f, 0f, 104f)
                curveTo(0f, 141.9f, 29.3f, 172.9f, 66.4f, 175.8f)
                curveTo(77.6f, 257.2f, 147.4f, 320f, 232f, 320f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, -192f)
                lineToRelative(-216f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveTo(58.7f, 80f, 72f, 80f)
                lineToRelative(384f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(72f, 32f)
                close()
                moveTo(224f, 456f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, -72.2f)
                lineToRelative(-64.1f, -22.4f)
                curveToRelative(-12.5f, -4.4f, -26.2f, 2.2f, -30.6f, 14.7f)
                reflectiveCurveToRelative(2.2f, 26.2f, 14.7f, 30.6f)
                lineToRelative(4.5f, 1.6f)
                curveTo(233f, 433.9f, 224f, 443.9f, 224f, 456f)
                close()
                moveToRelative(128f, 23.3f)
                curveToRelative(36.4f, -3.3f, 69.5f, -17.6f, 96.1f, -39.6f)
                lineToRelative(-86.5f, -34.6f)
                curveToRelative(-3f, 1.8f, -6.2f, 3.2f, -9.6f, 4.3f)
                lineToRelative(0f, 69.9f)
                close()
                moveTo(472.6f, 415f)
                curveToRelative(24.6f, -30.3f, 39.4f, -68.9f, 39.4f, -111f)
                curveToRelative(0f, -12.3f, -1.3f, -24.3f, -3.7f, -35.9f)
                lineTo(382.8f, 355.1f)
                curveToRelative(0.8f, 3.4f, 1.2f, 7f, 1.2f, 10.6f)
                curveToRelative(0f, 4.6f, -0.7f, 9f, -1.9f, 13.1f)
                lineTo(472.6f, 415f)
                close()
                moveTo(336f, 128f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 192f)
                lineToRelative(18.3f, 0f)
                curveToRelative(9.9f, 0f, 19.1f, 3.2f, 26.6f, 8.5f)
                lineToRelative(133.5f, -92.4f)
                curveTo(471.8f, 172.6f, 409.1f, 128f, 336f, 128f)
                close()
                moveTo(168f, 192f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _Shrimp!!
    }

@Suppress("ObjectPropertyName")
private var _Shrimp: ImageVector? = null
