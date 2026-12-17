package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vuetify: ImageVector
    get() {
        if (_Vuetify != null) {
            return _Vuetify!!
        }
        _Vuetify = ImageVector.Builder(
            name = "Vuetify",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.312f, 12.564f)
                lineTo(12.636f, 1.2f)
                horizontalLineTo(0f)
                lineToRelative(6.312f, 11.364f)
                close()
                moveTo(14.94f, 1.2f)
                lineTo(7.464f, 14.64f)
                lineTo(12f, 22.8f)
                lineTo(24f, 1.2f)
                horizontalLineToRelative(-9.06f)
                close()
                moveToRelative(4.98f, 2.4f)
                lineTo(12f, 17.856f)
                lineToRelative(-1.788f, -3.216f)
                lineTo(16.344f, 3.6f)
                horizontalLineToRelative(3.576f)
                close()
                moveTo(6.312f, 7.62f)
                lineTo(4.08f, 3.6f)
                horizontalLineToRelative(4.476f)
                lineTo(6.312f, 7.62f)
                close()
            }
        }.build()
        return _Vuetify!!
    }

@Suppress("ObjectPropertyName")
private var _Vuetify: ImageVector? = null
