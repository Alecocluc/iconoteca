package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elevenlabs: ImageVector
    get() {
        if (_Elevenlabs != null) {
            return _Elevenlabs!!
        }
        _Elevenlabs = ImageVector.Builder(
            name = "Elevenlabs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.6035f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(4.9317f)
                verticalLineTo(0f)
                close()
                moveToRelative(9.8613f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(4.9317f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Elevenlabs!!
    }

@Suppress("ObjectPropertyName")
private var _Elevenlabs: ImageVector? = null
