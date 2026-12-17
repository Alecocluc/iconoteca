package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mitsubishi: ImageVector
    get() {
        if (_Mitsubishi != null) {
            return _Mitsubishi!!
        }
        _Mitsubishi = ImageVector.Builder(
            name = "Mitsubishi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 22.38f)
                horizontalLineTo(0f)
                lineToRelative(4f, -6.92f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(8f)
                lineToRelative(-4f, -6.92f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(0f, -13.84f)
                lineToRelative(-4f, -6.92f)
                lineToRelative(-4f, 6.92f)
                lineToRelative(4f, 6.92f)
                close()
            }
        }.build()
        return _Mitsubishi!!
    }

@Suppress("ObjectPropertyName")
private var _Mitsubishi: ImageVector? = null
