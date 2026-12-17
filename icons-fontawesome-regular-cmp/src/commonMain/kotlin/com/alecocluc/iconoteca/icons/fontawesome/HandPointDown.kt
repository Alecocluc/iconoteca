package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HandPointDown: ImageVector
    get() {
        if (_HandPointDown != null) {
            return _HandPointDown!!
        }
        _HandPointDown = ImageVector.Builder(
            name = "HandPointDown",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 448f)
                lineToRelative(0f, -177.6f)
                curveToRelative(5.2f, 1f, 10.5f, 1.6f, 16f, 1.6f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                close()
                moveTo(80f, 224f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                lineToRelative(48f, 0f)
                curveToRelative(52.5f, 0f, 97.1f, 33.7f, 113.4f, 80.7f)
                curveToRelative(-3.1f, -0.5f, -6.2f, -0.7f, -9.4f, -0.7f)
                curveToRelative(-20f, 0f, -37.9f, 9.2f, -49.7f, 23.6f)
                curveToRelative(-9f, -4.9f, -19.4f, -7.6f, -30.3f, -7.6f)
                curveToRelative(-15.1f, 0f, -29f, 5.3f, -40f, 14f)
                curveToRelative(-11f, -8.8f, -24.9f, -14f, -40f, -14f)
                lineToRelative(-40f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-80f, 0f)
                close()
                moveTo(0f, 192f)
                lineToRelative(0f, 0f)
                curveToRelative(0f, 18f, 6f, 34.6f, 16f, 48f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -82f)
                curveToRelative(5.1f, 1.3f, 10.5f, 2f, 16f, 2f)
                curveToRelative(25.3f, 0f, 47.2f, -14.7f, 57.6f, -36f)
                curveToRelative(7f, 2.6f, 14.5f, 4f, 22.4f, 4f)
                curveToRelative(20f, 0f, 37.9f, -9.2f, 49.7f, -23.6f)
                curveToRelative(9f, 4.9f, 19.4f, 7.6f, 30.3f, 7.6f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -88f)
                curveTo(384f, 75.2f, 308.8f, 0f, 216f, 0f)
                lineTo(168f, 0f)
                curveTo(75.2f, 0f, 0f, 75.2f, 0f, 168f)
                lineToRelative(0f, 24f)
                close()
                moveToRelative(336f, 64f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 64f)
                close()
                moveTo(160f, 272f)
                curveToRelative(5.5f, 0f, 10.9f, -0.7f, 16f, -2f)
                lineToRelative(0f, 34f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                lineToRelative(16f, 0f)
                close()
                moveToRelative(64f, -24f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                reflectiveCurveToRelative(16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -24f)
                close()
            }
        }.build()
        return _HandPointDown!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointDown: ImageVector? = null
