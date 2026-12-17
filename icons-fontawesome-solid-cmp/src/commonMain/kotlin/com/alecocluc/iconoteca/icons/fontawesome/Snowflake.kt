package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Snowflake: ImageVector
    get() {
        if (_Snowflake != null) {
            return _Snowflake!!
        }
        _Snowflake = ImageVector.Builder(
            name = "Snowflake",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288.2f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 62.1f)
                lineToRelative(-15f, -15f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(49f, 49f)
                lineToRelative(0f, 70.6f)
                lineToRelative(-61.2f, -35.3f)
                lineToRelative(-17.9f, -66.9f)
                curveToRelative(-3.4f, -12.8f, -16.6f, -20.4f, -29.4f, -17f)
                reflectiveCurveTo(95.3f, 98f, 98.7f, 110.8f)
                lineToRelative(5.5f, 20.5f)
                lineToRelative(-53.7f, -31f)
                curveTo(35.2f, 91.5f, 15.6f, 96.7f, 6.8f, 112f)
                reflectiveCurveToRelative(-3.6f, 34.9f, 11.7f, 43.7f)
                lineToRelative(53.7f, 31f)
                lineToRelative(-20.5f, 5.5f)
                curveToRelative(-12.8f, 3.4f, -20.4f, 16.6f, -17f, 29.4f)
                reflectiveCurveToRelative(16.6f, 20.4f, 29.4f, 17f)
                lineToRelative(66.9f, -17.9f)
                lineToRelative(61.2f, 35.3f)
                lineToRelative(-61.2f, 35.3f)
                lineToRelative(-66.9f, -17.9f)
                curveToRelative(-12.8f, -3.4f, -26f, 4.2f, -29.4f, 17f)
                reflectiveCurveToRelative(4.2f, 26f, 17f, 29.4f)
                lineToRelative(20.5f, 5.5f)
                lineToRelative(-53.7f, 31f)
                curveTo(3.2f, 365.1f, -2f, 384.7f, 6.8f, 400f)
                reflectiveCurveToRelative(28.4f, 20.6f, 43.7f, 11.7f)
                lineToRelative(53.7f, -31f)
                lineToRelative(-5.5f, 20.5f)
                curveToRelative(-3.4f, 12.8f, 4.2f, 26f, 17f, 29.4f)
                reflectiveCurveToRelative(26f, -4.2f, 29.4f, -17f)
                lineToRelative(17.9f, -66.9f)
                lineToRelative(61.2f, -35.3f)
                lineToRelative(0f, 70.6f)
                lineToRelative(-49f, 49f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(15f, -15f)
                lineToRelative(0f, 62.1f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -62.1f)
                lineToRelative(15f, 15f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-49f, -49f)
                lineToRelative(0f, -70.6f)
                lineToRelative(61.2f, 35.3f)
                lineToRelative(17.9f, 66.9f)
                curveToRelative(3.4f, 12.8f, 16.6f, 20.4f, 29.4f, 17f)
                reflectiveCurveToRelative(20.4f, -16.6f, 17f, -29.4f)
                lineToRelative(-5.5f, -20.5f)
                lineToRelative(53.7f, 31f)
                curveToRelative(15.3f, 8.8f, 34.9f, 3.6f, 43.7f, -11.7f)
                reflectiveCurveToRelative(3.6f, -34.9f, -11.7f, -43.7f)
                lineToRelative(-53.7f, -31f)
                lineToRelative(20.5f, -5.5f)
                curveToRelative(12.8f, -3.4f, 20.4f, -16.6f, 17f, -29.4f)
                reflectiveCurveToRelative(-16.6f, -20.4f, -29.4f, -17f)
                lineToRelative(-66.9f, 17.9f)
                lineToRelative(-61.2f, -35.3f)
                lineToRelative(61.2f, -35.3f)
                lineToRelative(66.9f, 17.9f)
                curveToRelative(12.8f, 3.4f, 26f, -4.2f, 29.4f, -17f)
                reflectiveCurveToRelative(-4.2f, -26f, -17f, -29.4f)
                lineToRelative(-20.5f, -5.5f)
                lineToRelative(53.7f, -31f)
                curveToRelative(15.3f, -8.8f, 20.6f, -28.4f, 11.7f, -43.7f)
                reflectiveCurveToRelative(-28.4f, -20.5f, -43.7f, -11.7f)
                lineToRelative(-53.7f, 31f)
                lineToRelative(5.5f, -20.5f)
                curveToRelative(3.4f, -12.8f, -4.2f, -26f, -17f, -29.4f)
                reflectiveCurveToRelative(-26f, 4.2f, -29.4f, 17f)
                lineToRelative(-17.9f, 66.9f)
                lineToRelative(-61.2f, 35.3f)
                lineToRelative(0f, -70.6f)
                lineToRelative(49f, -49f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-15f, 15f)
                lineToRelative(0f, -62.1f)
                close()
            }
        }.build()
        return _Snowflake!!
    }

@Suppress("ObjectPropertyName")
private var _Snowflake: ImageVector? = null
