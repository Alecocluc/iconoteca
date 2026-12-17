package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Anthropic: ImageVector
    get() {
        if (_Anthropic != null) {
            return _Anthropic!!
        }
        _Anthropic = ImageVector.Builder(
            name = "Anthropic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.3041f, 3.541f)
                horizontalLineToRelative(-3.6718f)
                lineToRelative(6.696f, 16.918f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-10.6082f, 0f)
                lineTo(0f, 20.459f)
                horizontalLineToRelative(3.7442f)
                lineToRelative(1.3693f, -3.5527f)
                horizontalLineToRelative(7.0052f)
                lineToRelative(1.3693f, 3.5528f)
                horizontalLineToRelative(3.7442f)
                lineTo(10.5363f, 3.5409f)
                close()
                moveToRelative(-0.3712f, 10.2232f)
                lineToRelative(2.2914f, -5.9456f)
                lineToRelative(2.2914f, 5.9456f)
                close()
            }
        }.build()
        return _Anthropic!!
    }

@Suppress("ObjectPropertyName")
private var _Anthropic: ImageVector? = null
