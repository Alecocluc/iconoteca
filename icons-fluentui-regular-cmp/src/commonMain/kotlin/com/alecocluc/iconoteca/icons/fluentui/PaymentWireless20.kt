package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaymentWireless20: ImageVector
    get() {
        if (_PaymentWireless20 != null) {
            return _PaymentWireless20!!
        }
        _PaymentWireless20 = ImageVector.Builder(
            name = "PaymentWireless20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-0.64f, 4.14f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, -0.71f, 0f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.51f, 0f, 0.7f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 0f, 6.32f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.5f, 0f, 0.7f)
                curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0f)
                arcToRelative(5.37f, 5.37f, 0f, false, false, 0f, -7.72f)
                close()
                moveToRelative(-3.22f, 1f)
                curveToRelative(0.2f, -0.19f, 0.51f, -0.19f, 0.7f, 0f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, 0f, 5.71f)
                curveToRelative(-0.19f, 0.2f, -0.5f, 0.2f, -0.7f, 0f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0f, -0.72f)
                arcToRelative(3.07f, 3.07f, 0f, false, false, 0f, -4.27f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0f, -0.71f)
                close()
                moveToRelative(5.74f, -2f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.73f, 0f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.5f, 0f, 0.7f)
                arcToRelative(5.68f, 5.68f, 0f, false, true, 0f, 8.33f)
                curveToRelative(-0.2f, 0.19f, -0.2f, 0.5f, 0f, 0.69f)
                curveToRelative(0.2f, 0.19f, 0.53f, 0.19f, 0.73f, 0f)
                arcToRelative(6.62f, 6.62f, 0f, false, false, 0f, -9.72f)
                close()
            }
        }.build()
        return _PaymentWireless20!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentWireless20: ImageVector? = null
