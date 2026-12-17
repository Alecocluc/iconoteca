package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaymentWireless16: ImageVector
    get() {
        if (_PaymentWireless16 != null) {
            return _PaymentWireless16!!
        }
        _PaymentWireless16 = ImageVector.Builder(
            name = "PaymentWireless16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(1.86f, 3.14f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, -0.71f, 0f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.5f, 0f, 0.7f)
                arcToRelative(4.39f, 4.39f, 0f, false, true, 0f, 6.32f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.5f, 0f, 0.7f)
                curveToRelative(0.2f, 0.19f, 0.52f, 0.19f, 0.71f, 0f)
                arcToRelative(5.35f, 5.35f, 0f, false, false, 0f, -7.72f)
                close()
                moveToRelative(-2.02f, 1f)
                curveToRelative(-0.19f, -0.19f, -0.5f, -0.19f, -0.7f, 0f)
                curveToRelative(-0.19f, 0.2f, -0.19f, 0.53f, 0f, 0.72f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, 0f, 4.27f)
                curveToRelative(-0.19f, 0.2f, -0.19f, 0.52f, 0f, 0.72f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, 0f, -5.7f)
                close()
                moveToRelative(-2.7f, 1.01f)
                curveToRelative(0.18f, -0.2f, 0.49f, -0.2f, 0.67f, 0f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, 0f, 3.7f)
                curveToRelative(-0.18f, 0.2f, -0.49f, 0.2f, -0.67f, 0f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, 0f, -0.74f)
                curveToRelative(0.55f, -0.61f, 0.55f, -1.6f, 0f, -2.22f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, 0f, -0.74f)
                close()
            }
        }.build()
        return _PaymentWireless16!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentWireless16: ImageVector? = null
