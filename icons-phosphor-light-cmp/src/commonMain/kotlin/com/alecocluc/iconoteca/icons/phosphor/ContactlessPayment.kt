package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ContactlessPayment: ImageVector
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
                moveTo(95.31f, 101.2f)
                arcToRelative(57.37f, 57.37f, 0f, false, true, 0f, 53.6f)
                arcToRelative(6f, 6f, 0f, false, true, -10.62f, -5.6f)
                arcToRelative(44.75f, 44.75f, 0f, false, false, 0f, -42.4f)
                arcToRelative(6f, 6f, 0f, true, true, 10.62f, -5.6f)
                close()
                moveToRelative(47.86f, -34.49f)
                arcToRelative(6f, 6f, 0f, false, false, -2.46f, 8.12f)
                arcToRelative(112.67f, 112.67f, 0f, false, true, 0f, 106.34f)
                arcToRelative(6f, 6f, 0f, true, false, 10.58f, 5.66f)
                arcToRelative(124.65f, 124.65f, 0f, false, false, 0f, -117.66f)
                arcTo(6f, 6f, 0f, false, false, 143.17f, 66.71f)
                close()
                moveToRelative(-28f, 16f)
                arcToRelative(6f, 6f, 0f, false, false, -2.48f, 8.12f)
                arcToRelative(79f, 79f, 0f, false, true, 0f, 74.36f)
                arcToRelative(6f, 6f, 0f, false, false, 10.6f, 5.64f)
                arcToRelative(91f, 91f, 0f, false, false, 0f, -85.64f)
                arcTo(6f, 6f, 0f, false, false, 115.18f, 82.7f)
                close()
                moveTo(230f, 128f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(90f, 90f, 0f, true, false, -90f, 90f)
                arcTo(90.1f, 90.1f, 0f, false, false, 218f, 128f)
                close()
            }
        }.build()
        return _ContactlessPayment!!
    }

@Suppress("ObjectPropertyName")
private var _ContactlessPayment: ImageVector? = null
