package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SortNumericDown: ImageVector
    get() {
        if (_SortNumericDown != null) {
            return _SortNumericDown!!
        }
        _SortNumericDown = ImageVector.Builder(
            name = "SortNumericDown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(418.7f, 38f)
                curveToRelative(8.3f, 6f, 13.3f, 15.7f, 13.3f, 26f)
                lineToRelative(0f, 96f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -51.6f)
                lineToRelative(-5.9f, 2f)
                curveToRelative(-16.8f, 5.6f, -34.9f, -3.5f, -40.5f, -20.2f)
                reflectiveCurveToRelative(3.5f, -34.9f, 20.2f, -40.5f)
                lineToRelative(48f, -16f)
                curveToRelative(9.8f, -3.3f, 20.5f, -1.6f, 28.8f, 4.4f)
                close()
                moveTo(365.1f, 430.6f)
                lineToRelative(11.7f, -18f)
                curveToRelative(-32.9f, -9.9f, -56.8f, -40.5f, -56.8f, -76.6f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 22.9f, -6.6f, 45.3f, -19.1f, 64.5f)
                lineToRelative(-42.1f, 64.9f)
                curveToRelative(-9.6f, 14.8f, -29.4f, 19.1f, -44.3f, 9.4f)
                reflectiveCurveToRelative(-19.1f, -29.4f, -9.4f, -44.3f)
                close()
                moveTo(424f, 336f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(150.6f, 470.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-96f, -96f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineTo(96f, 370.7f)
                lineTo(96f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 306.7f)
                lineToRelative(41.4f, -41.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-96f, 96f)
                close()
            }
        }.build()
        return _SortNumericDown!!
    }

@Suppress("ObjectPropertyName")
private var _SortNumericDown: ImageVector? = null
