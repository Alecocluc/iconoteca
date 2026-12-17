package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ContactlessPayment: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(97.07f, 155.74f)
                arcToRelative(8f, 8f, 0f, true, true, -14.14f, -7.48f)
                arcToRelative(42.79f, 42.79f, 0f, false, false, 0f, -40.52f)
                arcToRelative(8f, 8f, 0f, false, true, 14.14f, -7.48f)
                arcTo(59.33f, 59.33f, 0f, false, true, 97.07f, 155.74f)
                close()
                moveToRelative(28f, 16f)
                arcToRelative(8f, 8f, 0f, true, true, -14.12f, -7.52f)
                arcToRelative(77.07f, 77.07f, 0f, false, false, 0f, -72.48f)
                arcToRelative(8f, 8f, 0f, true, true, 14.12f, -7.52f)
                arcTo(93f, 93f, 0f, false, true, 125.06f, 171.76f)
                close()
                moveToRelative(28f, 16f)
                arcTo(8f, 8f, 0f, false, true, 139f, 180.23f)
                arcToRelative(110.62f, 110.62f, 0f, false, false, 0f, -104.46f)
                arcToRelative(8f, 8f, 0f, false, true, 14.12f, -7.54f)
                arcTo(126.67f, 126.67f, 0f, false, true, 153.07f, 187.77f)
                close()
            }
        }.build()
        return _ContactlessPayment!!
    }

@Suppress("ObjectPropertyName")
private var _ContactlessPayment: ImageVector? = null
