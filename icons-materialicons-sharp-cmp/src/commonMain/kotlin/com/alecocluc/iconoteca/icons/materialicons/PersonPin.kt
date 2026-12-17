package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PersonPin: ImageVector
    get() {
        if (_PersonPin != null) {
            return _PersonPin!!
        }
        _PersonPin = ImageVector.Builder(
            name = "PersonPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(6f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(6f)
                verticalLineTo(2f)
                close()
                moveToRelative(-9f, 3.3f)
                curveToRelative(1.49f, 0f, 2.7f, 1.21f, 2.7f, 2.7f)
                reflectiveCurveToRelative(-1.21f, 2.7f, -2.7f, 2.7f)
                reflectiveCurveTo(9.3f, 9.49f, 9.3f, 8f)
                reflectiveCurveToRelative(1.21f, -2.7f, 2.7f, -2.7f)
                close()
                moveTo(18f, 16f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.9f)
                curveToRelative(0f, -2f, 4f, -3.1f, 6f, -3.1f)
                reflectiveCurveToRelative(6f, 1.1f, 6f, 3.1f)
                verticalLineToRelative(0.9f)
                close()
            }
        }.build()
        return _PersonPin!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPin: ImageVector? = null
