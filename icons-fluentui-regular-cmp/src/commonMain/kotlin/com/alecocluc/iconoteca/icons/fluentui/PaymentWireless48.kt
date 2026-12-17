package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaymentWireless48: ImageVector
    get() {
        if (_PaymentWireless48 != null) {
            return _PaymentWireless48!!
        }
        _PaymentWireless48 = ImageVector.Builder(
            name = "PaymentWireless48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(5.14f, 8.36f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -1.77f, 0f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, 0f, 1.77f)
                curveToRelative(5.5f, 5.45f, 5.5f, 14.29f, 0f, 19.74f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, 0f, 1.76f)
                curveToRelative(0.49f, 0.49f, 1.28f, 0.49f, 1.77f, 0f)
                arcToRelative(16.36f, 16.36f, 0f, false, false, 0f, -23.27f)
                close()
                moveToRelative(-7.76f, 3f)
                curveToRelative(0.5f, -0.48f, 1.31f, -0.48f, 1.82f, 0f)
                arcToRelative(11.73f, 11.73f, 0f, false, true, 0f, 17.28f)
                curveToRelative(-0.5f, 0.48f, -1.32f, 0.48f, -1.82f, 0f)
                curveToRelative(-0.5f, -0.47f, -0.5f, -1.24f, 0f, -1.71f)
                arcToRelative(9.4f, 9.4f, 0f, false, false, 0f, -13.86f)
                curveToRelative(-0.5f, -0.47f, -0.5f, -1.24f, 0f, -1.71f)
                close()
                moveToRelative(-5.51f, 3f)
                arcToRelative(1.26f, 1.26f, 0f, false, true, 1.77f, 0f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, 0f, 11.27f)
                curveToRelative(-0.49f, 0.5f, -1.28f, 0.5f, -1.77f, 0f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 0f, -1.76f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, 0f, -7.75f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, 0f, -1.76f)
                close()
            }
        }.build()
        return _PaymentWireless48!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentWireless48: ImageVector? = null
