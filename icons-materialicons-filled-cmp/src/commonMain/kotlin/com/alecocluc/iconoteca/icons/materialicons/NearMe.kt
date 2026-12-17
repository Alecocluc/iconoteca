package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NearMe: ImageVector
    get() {
        if (_NearMe != null) {
            return _NearMe!!
        }
        _NearMe = ImageVector.Builder(
            name = "NearMe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                lineTo(3f, 10.53f)
                verticalLineToRelative(0.98f)
                lineToRelative(6.84f, 2.65f)
                lineTo(12.48f, 21f)
                horizontalLineToRelative(0.98f)
                lineTo(21f, 3f)
                close()
            }
        }.build()
        return _NearMe!!
    }

@Suppress("ObjectPropertyName")
private var _NearMe: ImageVector? = null
