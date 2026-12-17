package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaymentWireless28: ImageVector
    get() {
        if (_PaymentWireless28 != null) {
            return _PaymentWireless28!!
        }
        _PaymentWireless28 = ImageVector.Builder(
            name = "PaymentWireless28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(3.26f, 5.22f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -1.04f, 0f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, 0f, 1.08f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, 0f, 11.4f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, 0f, 1.08f)
                curveToRelative(0.29f, 0.3f, 0.76f, 0.3f, 1.04f, 0f)
                arcToRelative(9.76f, 9.76f, 0f, false, false, 0f, -13.56f)
                close()
                moveToRelative(-4.8f, 2f)
                curveToRelative(0.3f, -0.3f, 0.78f, -0.3f, 1.07f, 0f)
                arcToRelative(6.77f, 6.77f, 0f, false, true, 0f, 9.56f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                arcToRelative(5.27f, 5.27f, 0f, false, false, 0f, -7.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(-2.66f, 2f)
                arcToRelative(0.78f, 0.78f, 0f, false, false, -1.08f, 0f)
                curveToRelative(-0.3f, 0.28f, -0.3f, 0.75f, 0f, 1.04f)
                curveToRelative(1f, 0.96f, 1f, 2.52f, 0f, 3.48f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.76f, 0f, 1.04f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.3f, 1.08f, 0f)
                arcToRelative(3.84f, 3.84f, 0f, false, false, 0f, -5.56f)
                close()
            }
        }.build()
        return _PaymentWireless28!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentWireless28: ImageVector? = null
