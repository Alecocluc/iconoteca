package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Yandex: ImageVector
    get() {
        if (_Yandex != null) {
            return _Yandex!!
        }
        _Yandex = ImageVector.Builder(
            name = "Yandex",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(153.1f, 315.8f)
                lineTo(65.7f, 512f)
                lineTo(2f, 512f)
                lineTo(98f, 302.2f)
                curveTo(52.9f, 279.3f, 22.8f, 237.8f, 22.8f, 161.1f)
                curveTo(22.7f, 53.7f, 90.8f, 0f, 171.7f, 0f)
                lineToRelative(82.3f, 0f)
                lineToRelative(0f, 512f)
                lineToRelative(-55.1f, 0f)
                lineToRelative(0f, -196.2f)
                lineToRelative(-45.8f, 0f)
                close()
                moveTo(198.9f, 46.5f)
                lineToRelative(-29.4f, 0f)
                curveToRelative(-44.4f, 0f, -87.4f, 29.4f, -87.4f, 114.6f)
                curveToRelative(0f, 82.3f, 39.4f, 108.8f, 87.4f, 108.8f)
                lineToRelative(29.4f, 0f)
                lineToRelative(0f, -223.4f)
                close()
            }
        }.build()
        return _Yandex!!
    }

@Suppress("ObjectPropertyName")
private var _Yandex: ImageVector? = null
