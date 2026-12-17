package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codeclimate: ImageVector
    get() {
        if (_Codeclimate != null) {
            return _Codeclimate!!
        }
        _Codeclimate = ImageVector.Builder(
            name = "Codeclimate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.125f, 5.272f)
                lineToRelative(-4.511f, 4.475f)
                lineToRelative(2.684f, 2.659f)
                lineToRelative(1.827f, -1.813f)
                lineToRelative(5.19f, 5.145f)
                lineTo(24f, 13.079f)
                close()
                moveTo(8.13f, 8.265f)
                lineTo(0f, 16.066f)
                lineToRelative(2.772f, 2.662f)
                lineToRelative(5.357f, -5.145f)
                lineToRelative(5.357f, 5.145f)
                lineToRelative(2.772f, -2.662f)
                close()
            }
        }.build()
        return _Codeclimate!!
    }

@Suppress("ObjectPropertyName")
private var _Codeclimate: ImageVector? = null
