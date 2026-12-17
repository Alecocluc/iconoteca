package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserInjured: ImageVector
    get() {
        if (_UserInjured != null) {
            return _UserInjured!!
        }
        _UserInjured = ImageVector.Builder(
            name = "UserInjured",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.7f, 80f)
                lineTo(334f, 80f)
                curveToRelative(-10.7f, -24.6f, -29.5f, -44.9f, -52.9f, -57.6f)
                lineTo(242.7f, 80f)
                close()
                moveToRelative(-0.9f, -70.7f)
                curveTo(236f, 8.4f, 230f, 8f, 224f, 8f)
                curveTo(174.8f, 8f, 132.5f, 37.6f, 114f, 80f)
                lineToRelative(80.6f, 0f)
                lineToRelative(47.1f, -70.7f)
                close()
                moveTo(224f, 248f)
                curveToRelative(66.3f, 0f, 120f, -53.7f, 120f, -120f)
                lineToRelative(-240f, 0f)
                curveToRelative(0f, 66.3f, 53.7f, 120f, 120f, 120f)
                close()
                moveTo(98.7f, 341.8f)
                curveTo(49.3f, 370.2f, 16f, 423.5f, 16f, 484.6f)
                curveTo(16f, 499.7f, 28.3f, 512f, 43.4f, 512f)
                lineToRelative(151f, 0f)
                lineToRelative(-95.8f, -170.2f)
                close()
                moveToRelative(45.1f, -17.7f)
                lineToRelative(42.7f, 75.9f)
                lineToRelative(85.5f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 11.4f, -2.4f, 22.2f, -6.7f, 32f)
                lineToRelative(59.2f, 0f)
                curveToRelative(15.1f, 0f, 27.4f, -12.3f, 27.4f, -27.4f)
                curveToRelative(0f, -90.9f, -73.7f, -164.6f, -164.6f, -164.6f)
                lineToRelative(-86.9f, 0f)
                curveToRelative(-12.6f, 0f, -24.9f, 1.4f, -36.7f, 4.1f)
                close()
                moveTo(213.5f, 448f)
                lineToRelative(36f, 64f)
                lineToRelative(22.5f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-58.5f, 0f)
                close()
            }
        }.build()
        return _UserInjured!!
    }

@Suppress("ObjectPropertyName")
private var _UserInjured: ImageVector? = null
