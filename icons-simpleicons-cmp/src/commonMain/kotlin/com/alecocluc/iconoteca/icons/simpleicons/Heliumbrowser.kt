package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Heliumbrowser: ImageVector
    get() {
        if (_Heliumbrowser != null) {
            return _Heliumbrowser!!
        }
        _Heliumbrowser = ImageVector.Builder(
            name = "Heliumbrowser",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.3081f, 22.2984f)
                lineTo(12f, 24f)
                lineToRelative(-2.3081f, -1.7016f)
                lineToRelative(1.0489f, -8.1189f)
                lineToRelative(-6.5174f, 4.9661f)
                lineTo(1.5938f, 18f)
                lineToRelative(0.321f, -2.8467f)
                lineTo(9.4808f, 12f)
                lineToRelative(-7.566f, -3.1533f)
                lineTo(1.5938f, 6f)
                lineToRelative(2.6296f, -1.1456f)
                lineToRelative(6.5174f, 4.9661f)
                lineToRelative(-1.049f, -8.119f)
                lineTo(12f, 0f)
                lineToRelative(2.3081f, 1.7016f)
                lineToRelative(-1.0488f, 8.1189f)
                lineToRelative(6.5173f, -4.9661f)
                lineTo(22.4062f, 6f)
                lineToRelative(-0.321f, 2.8467f)
                lineTo(14.5192f, 12f)
                lineToRelative(7.566f, 3.1533f)
                lineToRelative(0.321f, 2.8467f)
                lineToRelative(-2.6296f, 1.1456f)
                lineToRelative(-6.5173f, -4.9661f)
                close()
            }
        }.build()
        return _Heliumbrowser!!
    }

@Suppress("ObjectPropertyName")
private var _Heliumbrowser: ImageVector? = null
