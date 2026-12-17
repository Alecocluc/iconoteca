package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Ethereum: ImageVector
    get() {
        if (_Ethereum != null) {
            return _Ethereum!!
        }
        _Ethereum = ImageVector.Builder(
            name = "Ethereum",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311.9f, 260.8f)
                lineTo(160f, 353.6f)
                lineTo(8f, 260.8f)
                lineTo(160f, 0f)
                lineTo(311.9f, 260.8f)
                close()
                moveTo(160f, 383.4f)
                lineTo(8f, 290.6f)
                lineTo(160f, 512f)
                lineTo(312f, 290.6f)
                lineTo(160f, 383.4f)
                close()
            }
        }.build()
        return _Ethereum!!
    }

@Suppress("ObjectPropertyName")
private var _Ethereum: ImageVector? = null
