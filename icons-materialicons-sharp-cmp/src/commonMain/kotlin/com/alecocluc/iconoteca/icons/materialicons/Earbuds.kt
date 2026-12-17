package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Earbuds: ImageVector
    get() {
        if (_Earbuds != null) {
            return _Earbuds!!
        }
        _Earbuds = ImageVector.Builder(
            name = "Earbuds",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.2f, 3.01f)
                curveTo(4.44f, 2.89f, 3f, 4.42f, 3f, 6.19f)
                verticalLineTo(16f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-0.83f)
                curveToRelative(-1.61f, 0f, -3.06f, 1.18f, -3.17f, 2.79f)
                arcTo(3f, 3f, 0f, false, false, 17.8f, 21f)
                curveToRelative(1.76f, 0.12f, 3.2f, -1.42f, 3.2f, -3.18f)
                verticalLineTo(8f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                reflectiveCurveToRelative(-5f, 2.24f, -5f, 5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.83f)
                curveTo(7.44f, 9f, 8.89f, 7.82f, 9f, 6.21f)
                curveToRelative(0.11f, -1.68f, -1.17f, -3.1f, -2.8f, -3.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9f, 12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Earbuds!!
    }

@Suppress("ObjectPropertyName")
private var _Earbuds: ImageVector? = null
