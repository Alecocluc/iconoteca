package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MoneyCheckDollar: ImageVector
    get() {
        if (_MoneyCheckDollar != null) {
            return _MoneyCheckDollar!!
        }
        _MoneyCheckDollar = ImageVector.Builder(
            name = "MoneyCheckDollar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveTo(296f, 288f)
                lineToRelative(128f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-128f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(-24f, -88f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(128f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-128f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveTo(148f, 144f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                lineToRelative(0f, 4f)
                lineToRelative(8f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(-9f, 20f, -20f, 20f)
                lineToRelative(-47.5f, 0f)
                curveToRelative(-6.9f, 0f, -12.5f, 5.6f, -12.5f, 12.5f)
                curveToRelative(0f, 6.1f, 4.4f, 11.3f, 10.4f, 12.3f)
                lineToRelative(41.7f, 7f)
                curveToRelative(25.3f, 4.2f, 43.9f, 26.1f, 43.9f, 51.8f)
                curveToRelative(0f, 26.1f, -19f, 47.7f, -44f, 51.8f)
                lineToRelative(0f, 4.7f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -4f)
                lineToRelative(-24f, 0f)
                curveToRelative(-11f, 0f, -20f, -9f, -20f, -20f)
                reflectiveCurveToRelative(9f, -20f, 20f, -20f)
                lineToRelative(55.5f, 0f)
                curveToRelative(6.9f, 0f, 12.5f, -5.6f, 12.5f, -12.5f)
                curveToRelative(0f, -6.1f, -4.4f, -11.3f, -10.4f, -12.3f)
                lineToRelative(-41.7f, -7f)
                curveTo(94.5f, 268f, 76f, 246.1f, 76f, 220.5f)
                curveTo(76f, 191.7f, 99.2f, 168.3f, 128f, 168f)
                lineToRelative(0f, -4f)
                curveToRelative(0f, -11f, 9f, -20f, 20f, -20f)
                close()
            }
        }.build()
        return _MoneyCheckDollar!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyCheckDollar: ImageVector? = null
