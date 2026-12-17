package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Expertsexchange: ImageVector
    get() {
        if (_Expertsexchange != null) {
            return _Expertsexchange!!
        }
        _Expertsexchange = ImageVector.Builder(
            name = "Expertsexchange",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.28f, 0.9f)
                horizontalLineTo(0f)
                lineTo(8.36f, 12f)
                lineTo(0f, 23.1f)
                horizontalLineToRelative(7.28f)
                lineTo(15.64f, 12f)
                close()
                moveTo(24f, 0.9f)
                horizontalLineToRelative(-7.28f)
                lineToRelative(-2.3f, 3.06f)
                lineToRelative(3.64f, 4.82f)
                close()
                moveTo(14.42f, 20.05f)
                lineToRelative(2.3f, 3.05f)
                horizontalLineTo(24f)
                lineToRelative(-5.94f, -7.88f)
                close()
            }
        }.build()
        return _Expertsexchange!!
    }

@Suppress("ObjectPropertyName")
private var _Expertsexchange: ImageVector? = null
