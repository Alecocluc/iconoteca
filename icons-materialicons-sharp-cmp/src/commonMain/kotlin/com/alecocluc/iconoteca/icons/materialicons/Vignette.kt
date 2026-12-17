package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Vignette: ImageVector
    get() {
        if (_Vignette != null) {
            return _Vignette!!
        }
        _Vignette = ImageVector.Builder(
            name = "Vignette",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3f)
                horizontalLineTo(1f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(22f)
                verticalLineTo(3f)
                close()
                moveTo(12f, 18f)
                curveToRelative(-4.42f, 0f, -8f, -2.69f, -8f, -6f)
                reflectiveCurveToRelative(3.58f, -6f, 8f, -6f)
                reflectiveCurveToRelative(8f, 2.69f, 8f, 6f)
                reflectiveCurveToRelative(-3.58f, 6f, -8f, 6f)
                close()
            }
        }.build()
        return _Vignette!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette: ImageVector? = null
