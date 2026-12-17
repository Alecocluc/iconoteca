package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MoneyBillTransfer: ImageVector
    get() {
        if (_MoneyBillTransfer != null) {
            return _MoneyBillTransfer!!
        }
        _MoneyBillTransfer = ImageVector.Builder(
            name = "MoneyBillTransfer",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(31f, 105f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineTo(103f, -1f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-31f, 31f)
                lineToRelative(67.7f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(338.3f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 178.2f)
                lineToRelative(-5.1f, -5.1f)
                curveToRelative(-28.1f, -28.1f, -73.7f, -28.1f, -101.8f, 0f)
                curveToRelative(-27.2f, 27.2f, -28.1f, 70.6f, -2.8f, 98.9f)
                lineToRelative(67.7f, 0f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-72f, 72f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(31f, -31f)
                lineToRelative(-406.1f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -178.2f)
                lineToRelative(5.1f, 5.1f)
                curveToRelative(28.1f, 28.1f, 73.7f, 28.1f, 101.8f, 0f)
                curveToRelative(27.2f, -27.2f, 28.1f, -70.6f, 2.8f, -98.9f)
                lineToRelative(-67.7f, 0f)
                lineToRelative(31f, 31f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineTo(31f, 105f)
                close()
                moveTo(416f, 256f)
                arcToRelative(96f, 96f, 0f, true, false, -192f, 0f)
                arcToRelative(96f, 96f, 0f, true, false, 192f, 0f)
                close()
                moveToRelative(88f, -64.5f)
                curveToRelative(4.4f, 0.5f, 8f, -3.1f, 8f, -7.5f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -4.4f, -3.6f, -8f, -8f, -8f)
                lineToRelative(-48f, 0f)
                curveToRelative(-4.4f, 0f, -8.1f, 3.6f, -7.5f, 8f)
                curveToRelative(3.6f, 29f, 26.6f, 51.9f, 55.5f, 55.5f)
                close()
                moveToRelative(-368f, 129f)
                curveToRelative(-4.4f, -0.5f, -8f, 3.1f, -8f, 7.5f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 4.4f, 3.6f, 8f, 8f, 8f)
                lineToRelative(48f, 0f)
                curveToRelative(4.4f, 0f, 8.1f, -3.6f, 7.5f, -8f)
                curveToRelative(-3.6f, -29f, -26.6f, -51.9f, -55.5f, -55.5f)
                close()
            }
        }.build()
        return _MoneyBillTransfer!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyBillTransfer: ImageVector? = null
