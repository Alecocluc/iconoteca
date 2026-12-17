package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ContactlessPayment: ImageVector
    get() {
        if (_ContactlessPayment != null) {
            return _ContactlessPayment!!
        }
        _ContactlessPayment = ImageVector.Builder(
            name = "ContactlessPayment",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152.58f, 66.35f)
                arcToRelative(130.61f, 130.61f, 0f, false, true, 0f, 123.3f)
                arcToRelative(12f, 12f, 0f, true, true, -21.17f, -11.3f)
                arcToRelative(106.7f, 106.7f, 0f, false, false, 0f, -100.7f)
                arcToRelative(12f, 12f, 0f, true, true, 21.16f, -11.3f)
                close()
                moveTo(100.36f, 77.41f)
                arcToRelative(12f, 12f, 0f, false, false, -5f, 16.23f)
                arcToRelative(73f, 73f, 0f, false, true, 0f, 68.72f)
                arcToRelative(12f, 12f, 0f, true, false, 21.18f, 11.28f)
                arcToRelative(97f, 97f, 0f, false, false, 0f, -91.28f)
                arcTo(12f, 12f, 0f, false, false, 100.36f, 77.41f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
            }
        }.build()
        return _ContactlessPayment!!
    }

@Suppress("ObjectPropertyName")
private var _ContactlessPayment: ImageVector? = null
