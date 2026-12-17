package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaymentWireless32: ImageVector
    get() {
        if (_PaymentWireless32 != null) {
            return _PaymentWireless32!!
        }
        _PaymentWireless32 = ImageVector.Builder(
            name = "PaymentWireless32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(17.73f, -7.71f)
                arcToRelative(1.03f, 1.03f, 0f, false, false, -1.43f, 0f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, 0f, 1.4f)
                arcToRelative(8.78f, 8.78f, 0f, false, true, 0f, 12.62f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, 0f, 1.4f)
                curveToRelative(0.4f, 0.39f, 1.03f, 0.39f, 1.43f, 0f)
                arcToRelative(10.73f, 10.73f, 0f, false, false, 0f, -15.42f)
                close()
                moveToRelative(-5.44f, 2f)
                curveToRelative(-0.39f, 0.4f, -0.39f, 1.04f, 0f, 1.44f)
                arcToRelative(6.14f, 6.14f, 0f, false, true, 0f, 8.55f)
                curveToRelative(-0.39f, 0.4f, -0.39f, 1.03f, 0f, 1.43f)
                curveToRelative(0.39f, 0.4f, 1.01f, 0.4f, 1.4f, 0f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, 0f, -11.41f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, -1.4f, 0f)
                close()
                moveToRelative(-2.67f, 2.02f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, -1.34f, 0f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 0f, 1.48f)
                arcToRelative(3.36f, 3.36f, 0f, false, true, 0f, 4.42f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 0f, 1.48f)
                curveToRelative(0.37f, 0.41f, 0.97f, 0.41f, 1.34f, 0f)
                arcToRelative(5.62f, 5.62f, 0f, false, false, 0f, -7.38f)
                close()
            }
        }.build()
        return _PaymentWireless32!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentWireless32: ImageVector? = null
