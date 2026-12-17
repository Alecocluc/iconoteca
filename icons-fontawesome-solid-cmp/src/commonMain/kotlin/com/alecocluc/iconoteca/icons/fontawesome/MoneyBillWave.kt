package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MoneyBillWave: ImageVector
    get() {
        if (_MoneyBillWave != null) {
            return _MoneyBillWave!!
        }
        _MoneyBillWave = ImageVector.Builder(
            name = "MoneyBillWave",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 419.6f)
                lineTo(0f, 109.5f)
                curveToRelative(0f, -23.2f, 24.1f, -38.6f, 46.3f, -32f)
                curveToRelative(87.7f, 26.2f, 149.7f, 5.5f, 212.1f, -15.3f)
                curveToRelative(64.5f, -21.5f, 129.4f, -43.1f, 223.3f, -13.1f)
                curveToRelative(18.5f, 5.9f, 30.3f, 23.8f, 30.3f, 43.3f)
                lineToRelative(0f, 310.1f)
                curveToRelative(0f, 23.2f, -24.1f, 38.6f, -46.2f, 32f)
                curveToRelative(-87.7f, -26.2f, -149.8f, -5.5f, -212.1f, 15.3f)
                curveToRelative(-64.5f, 21.5f, -129.4f, 43.1f, -223.3f, 13.1f)
                curveToRelative(-18.5f, -5.9f, -30.3f, -23.8f, -30.3f, -43.3f)
                close()
                moveTo(336f, 256f)
                curveToRelative(0f, -53f, -35.8f, -96f, -80f, -96f)
                reflectiveCurveToRelative(-80f, 43f, -80f, 96f)
                reflectiveCurveToRelative(35.8f, 96f, 80f, 96f)
                reflectiveCurveToRelative(80f, -43f, 80f, -96f)
                close()
                moveTo(120f, 413.6f)
                curveToRelative(4.4f, 0f, 7.9f, -3.8f, 7.2f, -8.1f)
                curveToRelative(-4.6f, -27.8f, -27f, -49.5f, -55.2f, -53f)
                curveToRelative(-4.4f, -0.5f, -8f, 3.1f, -8f, 7.5f)
                lineToRelative(0f, 39.9f)
                curveToRelative(0f, 3.6f, 2.4f, 6.8f, 6f, 7.7f)
                curveToRelative(17.9f, 4.2f, 34.3f, 6.1f, 50f, 6.1f)
                close()
                moveToRelative(318.5f, -51.1f)
                curveToRelative(5f, 0.8f, 9.5f, -3f, 9.5f, -8f)
                lineToRelative(0f, -42.6f)
                curveToRelative(0f, -4.4f, -3.6f, -8.1f, -8f, -7.5f)
                curveToRelative(-25.2f, 3.1f, -45.9f, 20.9f, -53.2f, 44.6f)
                curveToRelative(-1.4f, 4.7f, 2.3f, 9.1f, 7.2f, 9.2f)
                curveToRelative(14.2f, 0.4f, 29f, 1.7f, 44.4f, 4.3f)
                close()
                moveTo(448f, 152f)
                lineToRelative(0f, -39.9f)
                curveToRelative(0f, -3.6f, -2.5f, -6.8f, -6f, -7.7f)
                curveToRelative(-17.9f, -4.2f, -34.3f, -6.1f, -50f, -6.1f)
                curveToRelative(-4.4f, 0f, -7.9f, 3.8f, -7.2f, 8.1f)
                curveToRelative(4.6f, 27.8f, 27f, 49.5f, 55.2f, 53f)
                curveToRelative(4.4f, 0.5f, 8f, -3.1f, 8f, -7.5f)
                close()
                moveTo(125.2f, 162.9f)
                curveToRelative(1.4f, -4.7f, -2.3f, -9.1f, -7.2f, -9.2f)
                curveToRelative(-14.2f, -0.4f, -29f, -1.7f, -44.4f, -4.3f)
                curveToRelative(-5f, -0.8f, -9.5f, 3f, -9.5f, 8f)
                lineTo(64f, 200f)
                curveToRelative(0f, 4.4f, 3.6f, 8.1f, 8f, 7.5f)
                curveToRelative(25.2f, -3.1f, 45.9f, -20.9f, 53.2f, -44.6f)
                close()
            }
        }.build()
        return _MoneyBillWave!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyBillWave: ImageVector? = null
