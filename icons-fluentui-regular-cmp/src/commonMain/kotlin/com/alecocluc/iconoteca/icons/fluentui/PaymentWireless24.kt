package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaymentWireless24: ImageVector
    get() {
        if (_PaymentWireless24 != null) {
            return _PaymentWireless24!!
        }
        _PaymentWireless24 = ImageVector.Builder(
            name = "PaymentWireless24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(2.34f, 4.2f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -1.11f, 0f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.74f, 0f, 1.01f)
                arcToRelative(6.32f, 6.32f, 0f, false, true, 0f, 9.58f)
                curveToRelative(-0.3f, 0.27f, -0.3f, 0.72f, 0f, 1f)
                reflectiveCurveToRelative(0.8f, 0.28f, 1.11f, 0f)
                arcToRelative(7.65f, 7.65f, 0f, false, false, 0f, -11.58f)
                close()
                moveToRelative(-4.12f, 1.52f)
                curveToRelative(0.29f, -0.3f, 0.76f, -0.3f, 1.05f, 0f)
                arcToRelative(6.14f, 6.14f, 0f, false, true, 0f, 8.56f)
                curveToRelative(-0.3f, 0.3f, -0.76f, 0.3f, -1.05f, 0f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0f, -1.07f)
                arcToRelative(4.6f, 4.6f, 0f, false, false, 0f, -6.42f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0f, -1.07f)
                close()
                moveTo(8.3f, 9.22f)
                arcToRelative(0.78f, 0.78f, 0f, false, false, -1.08f, 0f)
                curveToRelative(-0.3f, 0.28f, -0.3f, 0.75f, 0f, 1.04f)
                curveToRelative(1f, 0.96f, 1f, 2.52f, 0f, 3.48f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.76f, 0f, 1.04f)
                curveToRelative(0.3f, 0.3f, 0.78f, 0.3f, 1.08f, 0f)
                arcToRelative(3.84f, 3.84f, 0f, false, false, 0f, -5.56f)
                close()
            }
        }.build()
        return _PaymentWireless24!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentWireless24: ImageVector? = null
