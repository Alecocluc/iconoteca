package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.YandexInternational: ImageVector
    get() {
        if (_YandexInternational != null) {
            return _YandexInternational!!
        }
        _YandexInternational = ImageVector.Builder(
            name = "YandexInternational",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(129.5f, 512f)
                lineToRelative(0f, -166.1f)
                lineToRelative(-111f, -297.9f)
                lineToRelative(55.8f, 0f)
                lineToRelative(81.8f, 229.7f)
                lineToRelative(94.1f, -277.7f)
                lineToRelative(51.3f, 0f)
                lineToRelative(-120.7f, 347.8f)
                lineToRelative(0f, 164.2f)
                lineToRelative(-51.3f, 0f)
                close()
            }
        }.build()
        return _YandexInternational!!
    }

@Suppress("ObjectPropertyName")
private var _YandexInternational: ImageVector? = null
