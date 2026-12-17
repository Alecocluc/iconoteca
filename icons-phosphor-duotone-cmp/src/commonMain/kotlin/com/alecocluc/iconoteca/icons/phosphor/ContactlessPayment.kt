package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ContactlessPayment: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveTo(97.07f, 100.26f)
                arcToRelative(59.33f, 59.33f, 0f, false, true, 0f, 55.48f)
                arcToRelative(8f, 8f, 0f, true, true, -14.14f, -7.48f)
                arcToRelative(42.79f, 42.79f, 0f, false, false, 0f, -40.52f)
                arcToRelative(8f, 8f, 0f, false, true, 14.14f, -7.48f)
                close()
                moveToRelative(56f, -32f)
                arcToRelative(126.67f, 126.67f, 0f, false, true, 0f, 119.54f)
                arcTo(8f, 8f, 0f, false, true, 139f, 180.23f)
                arcToRelative(110.62f, 110.62f, 0f, false, false, 0f, -104.46f)
                arcToRelative(8f, 8f, 0f, false, true, 14.12f, -7.54f)
                close()
                moveToRelative(-28f, 16f)
                arcToRelative(93f, 93f, 0f, false, true, 0f, 87.52f)
                arcToRelative(8f, 8f, 0f, true, true, -14.12f, -7.52f)
                arcToRelative(77f, 77f, 0f, false, false, 0f, -72.48f)
                arcToRelative(8f, 8f, 0f, true, true, 14.12f, -7.52f)
                close()
            }
        }.build()
        return _ContactlessPayment!!
    }

@Suppress("ObjectPropertyName")
private var _ContactlessPayment: ImageVector? = null
