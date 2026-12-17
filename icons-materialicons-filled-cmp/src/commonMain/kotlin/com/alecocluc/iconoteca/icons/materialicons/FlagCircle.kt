package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FlagCircle: ImageVector
    get() {
        if (_FlagCircle != null) {
            return _FlagCircle!!
        }
        _FlagCircle = ImageVector.Builder(
            name = "FlagCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(6f, 13f)
                horizontalLineToRelative(-5f)
                lineToRelative(-1f, -2f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                lineToRelative(1f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _FlagCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCircle: ImageVector? = null
