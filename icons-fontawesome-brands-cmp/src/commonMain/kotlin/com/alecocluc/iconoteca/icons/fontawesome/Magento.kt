package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Magento: ImageVector
    get() {
        if (_Magento != null) {
            return _Magento!!
        }
        _Magento = ImageVector.Builder(
            name = "Magento",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(445.9f, 127.9f)
                lineToRelative(0f, 256.1f)
                lineToRelative(-63.4f, 36.5f)
                lineToRelative(0f, -255.8f)
                lineToRelative(-158.5f, -91.6f)
                lineToRelative(-158.6f, 91.6f)
                lineToRelative(0.4f, 255.9f)
                lineToRelative(-63.3f, -36.6f)
                lineToRelative(0f, -255.9f)
                lineToRelative(221.9f, -128.1f)
                lineToRelative(221.5f, 127.9f)
                close()
                moveTo(255.8f, 420.5f)
                lineToRelative(-31.6f, 18.4f)
                lineToRelative(-31.8f, -18.2f)
                lineToRelative(0f, -256f)
                lineToRelative(-63.3f, 36.6f)
                lineToRelative(0.1f, 255.9f)
                lineToRelative(94.9f, 54.9f)
                lineToRelative(95.1f, -54.9f)
                lineToRelative(0f, -256f)
                lineToRelative(-63.4f, -36.6f)
                lineToRelative(0f, 255.9f)
                close()
            }
        }.build()
        return _Magento!!
    }

@Suppress("ObjectPropertyName")
private var _Magento: ImageVector? = null
