package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Osano: ImageVector
    get() {
        if (_Osano != null) {
            return _Osano!!
        }
        _Osano = ImageVector.Builder(
            name = "Osano",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.091f)
                arcTo(5.909f, 5.909f, 0f, true, false, 17.909f, 12f)
                arcTo(5.91f, 5.91f, 0f, false, false, 12f, 6.091f)
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, true, true, 0f, 12f)
                arcTo(12f, 12f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _Osano!!
    }

@Suppress("ObjectPropertyName")
private var _Osano: ImageVector? = null
