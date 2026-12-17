package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TransitEnterexit: ImageVector
    get() {
        if (_TransitEnterexit != null) {
            return _TransitEnterexit!!
        }
        _TransitEnterexit = ImageVector.Builder(
            name = "TransitEnterexit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.98f, 6f)
                lineTo(9f, 12.77f)
                verticalLineTo(8f)
                horizontalLineTo(6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-4.85f)
                lineTo(18f, 8.03f)
                close()
            }
        }.build()
        return _TransitEnterexit!!
    }

@Suppress("ObjectPropertyName")
private var _TransitEnterexit: ImageVector? = null
