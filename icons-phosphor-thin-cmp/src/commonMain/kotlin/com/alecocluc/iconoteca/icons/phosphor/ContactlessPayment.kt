package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ContactlessPayment: ImageVector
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
                moveTo(93.54f, 102.13f)
                arcToRelative(55.39f, 55.39f, 0f, false, true, 0f, 51.74f)
                arcTo(4f, 4f, 0f, false, true, 90f, 156f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -1.87f, -0.46f)
                arcToRelative(4f, 4f, 0f, false, true, -1.67f, -5.41f)
                arcToRelative(46.73f, 46.73f, 0f, false, false, 0f, -44.26f)
                arcToRelative(4f, 4f, 0f, true, true, 7.08f, -3.74f)
                close()
                moveToRelative(50.58f, -33.66f)
                arcToRelative(4f, 4f, 0f, false, false, -1.65f, 5.41f)
                arcToRelative(114.67f, 114.67f, 0f, false, true, 0f, 108.24f)
                arcToRelative(4f, 4f, 0f, true, false, 7.06f, 3.76f)
                arcToRelative(122.65f, 122.65f, 0f, false, false, 0f, -115.76f)
                arcTo(4f, 4f, 0f, false, false, 144.12f, 68.47f)
                close()
                moveToRelative(-28f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, -1.65f, 5.41f)
                arcToRelative(81f, 81f, 0f, false, true, 0f, 76.24f)
                arcToRelative(4f, 4f, 0f, true, false, 7.06f, 3.76f)
                arcToRelative(89f, 89f, 0f, false, false, 0f, -83.76f)
                arcTo(4f, 4f, 0f, false, false, 116.12f, 84.47f)
                close()
                moveTo(228f, 128f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
            }
        }.build()
        return _ContactlessPayment!!
    }

@Suppress("ObjectPropertyName")
private var _ContactlessPayment: ImageVector? = null
