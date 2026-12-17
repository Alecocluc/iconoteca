package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Snowflake: ImageVector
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
                moveTo(280.1f, -8f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 78.1f)
                lineToRelative(-23f, -23f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(57f, 57f)
                lineToRelative(0f, 76.5f)
                lineToRelative(-66.2f, -38.2f)
                lineToRelative(-20.9f, -77.8f)
                curveToRelative(-3.4f, -12.8f, -16.6f, -20.4f, -29.4f, -17f)
                reflectiveCurveTo(95.2f, 98f, 98.7f, 110.8f)
                lineToRelative(8.4f, 31.5f)
                lineToRelative(-67.6f, -39f)
                curveTo(28f, 96.6f, 13.3f, 100.5f, 6.7f, 112f)
                reflectiveCurveTo(4f, 138.2f, 15.5f, 144.8f)
                lineToRelative(67.6f, 39f)
                lineToRelative(-31.5f, 8.4f)
                curveToRelative(-12.8f, 3.4f, -20.4f, 16.6f, -17f, 29.4f)
                reflectiveCurveToRelative(16.6f, 20.4f, 29.4f, 17f)
                lineToRelative(77.8f, -20.9f)
                lineToRelative(66.2f, 38.2f)
                lineToRelative(-66.2f, 38.2f)
                lineToRelative(-77.8f, -20.9f)
                curveToRelative(-12.8f, -3.4f, -26f, 4.2f, -29.4f, 17f)
                reflectiveCurveToRelative(4.2f, 26f, 17f, 29.4f)
                lineToRelative(31.5f, 8.4f)
                lineToRelative(-67.6f, 39f)
                curveTo(4f, 373.8f, 0.1f, 388.5f, 6.7f, 400f)
                reflectiveCurveToRelative(21.3f, 15.4f, 32.8f, 8.8f)
                lineToRelative(67.6f, -39f)
                lineToRelative(-8.4f, 31.5f)
                curveToRelative(-3.4f, 12.8f, 4.2f, 26f, 17f, 29.4f)
                reflectiveCurveToRelative(26f, -4.2f, 29.4f, -17f)
                lineToRelative(20.9f, -77.8f)
                lineToRelative(66.2f, -38.2f)
                lineToRelative(0f, 76.5f)
                lineToRelative(-57f, 57f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(23f, -23f)
                lineToRelative(0f, 78.1f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -78.1f)
                lineToRelative(23f, 23f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-57f, -57f)
                lineToRelative(0f, -76.5f)
                lineToRelative(66.2f, 38.2f)
                lineToRelative(20.9f, 77.8f)
                curveToRelative(3.4f, 12.8f, 16.6f, 20.4f, 29.4f, 17f)
                reflectiveCurveToRelative(20.4f, -16.6f, 17f, -29.4f)
                lineToRelative(-8.4f, -31.5f)
                lineToRelative(67.6f, 39f)
                curveToRelative(11.5f, 6.6f, 26.2f, 2.7f, 32.8f, -8.8f)
                reflectiveCurveToRelative(2.7f, -26.2f, -8.8f, -32.8f)
                lineToRelative(-67.6f, -39f)
                lineToRelative(31.5f, -8.4f)
                curveToRelative(12.8f, -3.4f, 20.4f, -16.6f, 17f, -29.4f)
                reflectiveCurveToRelative(-16.6f, -20.4f, -29.4f, -17f)
                lineToRelative(-77.8f, 20.9f)
                lineToRelative(-66.2f, -38.2f)
                lineToRelative(66.2f, -38.2f)
                lineToRelative(77.8f, 20.9f)
                curveToRelative(12.8f, 3.4f, 26f, -4.2f, 29.4f, -17f)
                reflectiveCurveToRelative(-4.2f, -26f, -17f, -29.4f)
                lineToRelative(-31.5f, -8.4f)
                lineToRelative(67.6f, -39f)
                curveToRelative(11.5f, -6.6f, 15.4f, -21.3f, 8.8f, -32.8f)
                reflectiveCurveToRelative(-21.3f, -15.4f, -32.8f, -8.8f)
                lineToRelative(-67.6f, 39f)
                lineToRelative(8.4f, -31.5f)
                curveToRelative(3.4f, -12.8f, -4.2f, -26f, -17f, -29.4f)
                reflectiveCurveToRelative(-26f, 4.2f, -29.4f, 17f)
                lineToRelative(-20.9f, 77.8f)
                lineToRelative(-66.2f, 38.2f)
                lineToRelative(0f, -76.5f)
                lineToRelative(57f, -57f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-23f, 23f)
                lineToRelative(0f, -78.1f)
                close()
            }
        }.build()
        return _Snowflake!!
    }

@Suppress("ObjectPropertyName")
private var _Snowflake: ImageVector? = null
