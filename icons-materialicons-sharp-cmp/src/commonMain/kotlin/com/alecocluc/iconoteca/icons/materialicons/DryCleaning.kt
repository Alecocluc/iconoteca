package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DryCleaning: ImageVector
    get() {
        if (_DryCleaning != null) {
            return _DryCleaning!!
        }
        _DryCleaning = ImageVector.Builder(
            name = "DryCleaning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 12f)
                lineToRelative(-8f, -3.56f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -1.84f, -1.66f, -3.3f, -3.56f, -2.95f)
                curveToRelative(-1.18f, 0.22f, -2.15f, 1.17f, -2.38f, 2.35f)
                curveToRelative(-0.3f, 1.56f, 0.6f, 2.94f, 1.94f, 3.42f)
                verticalLineToRelative(0.63f)
                lineToRelative(-8f, 3.56f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.7f)
                lineToRelative(7f, -3.11f)
                lineToRelative(7f, 3.11f)
                verticalLineToRelative(0.7f)
                close()
            }
        }.build()
        return _DryCleaning!!
    }

@Suppress("ObjectPropertyName")
private var _DryCleaning: ImageVector? = null
