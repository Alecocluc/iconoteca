package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 17f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(7f, -12f)
                lineTo(5.33f, 15f)
                horizontalLineToRelative(13.34f)
                lineTo(12f, 5f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
