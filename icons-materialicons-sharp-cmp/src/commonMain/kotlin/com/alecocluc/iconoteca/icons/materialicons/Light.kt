package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Light: ImageVector
    get() {
        if (_Light != null) {
            return _Light!!
        }
        _Light = ImageVector.Builder(
            name = "Light",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.06f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.06f)
                arcTo(9.006f, 9.006f, 0f, false, false, 3.22f, 17f)
                horizontalLineTo(8f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                horizontalLineToRelative(4.78f)
                arcTo(9.006f, 9.006f, 0f, false, false, 13f, 6.06f)
                close()
                moveTo(12f, 15f)
                horizontalLineTo(5f)
                curveToRelative(0f, -3.86f, 3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Light!!
    }

@Suppress("ObjectPropertyName")
private var _Light: ImageVector? = null
