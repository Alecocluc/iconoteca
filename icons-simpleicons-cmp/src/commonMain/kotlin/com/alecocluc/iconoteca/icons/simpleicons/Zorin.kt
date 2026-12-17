package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zorin: ImageVector
    get() {
        if (_Zorin != null) {
            return _Zorin!!
        }
        _Zorin = ImageVector.Builder(
            name = "Zorin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18.944f)
                lineTo(5.995f, 22.4f)
                horizontalLineToRelative(12.01f)
                lineTo(20f, 18.944f)
                horizontalLineTo(4f)
                close()
                moveTo(24f, 12f)
                lineToRelative(-2.013f, 3.488f)
                horizontalLineTo(9.216f)
                lineToRelative(12.771f, -6.976f)
                lineTo(24f, 12f)
                close()
                moveTo(0f, 12f)
                lineToRelative(2.013f, -3.488f)
                horizontalLineToRelative(12.771f)
                lineTo(2.013f, 15.488f)
                lineTo(0f, 12f)
                close()
                moveToRelative(4f, -6.944f)
                lineTo(5.995f, 1.6f)
                horizontalLineToRelative(12.01f)
                lineTo(20f, 5.056f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Zorin!!
    }

@Suppress("ObjectPropertyName")
private var _Zorin: ImageVector? = null
