package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ethereum: ImageVector
    get() {
        if (_Ethereum != null) {
            return _Ethereum!!
        }
        _Ethereum = ImageVector.Builder(
            name = "Ethereum",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.944f, 17.97f)
                lineTo(4.58f, 13.62f)
                lineTo(11.943f, 24f)
                lineToRelative(7.37f, -10.38f)
                lineToRelative(-7.372f, 4.35f)
                horizontalLineToRelative(0.003f)
                close()
                moveTo(12.056f, 0f)
                lineTo(4.69f, 12.223f)
                lineToRelative(7.365f, 4.354f)
                lineToRelative(7.365f, -4.35f)
                lineTo(12.056f, 0f)
                close()
            }
        }.build()
        return _Ethereum!!
    }

@Suppress("ObjectPropertyName")
private var _Ethereum: ImageVector? = null
