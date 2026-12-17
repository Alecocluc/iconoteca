package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LocalLaundryService: ImageVector
    get() {
        if (_LocalLaundryService != null) {
            return _LocalLaundryService!!
        }
        _LocalLaundryService = ImageVector.Builder(
            name = "LocalLaundryService",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.17f, 16.83f)
                curveToRelative(1.56f, 1.56f, 4.1f, 1.56f, 5.66f, 0f)
                reflectiveCurveToRelative(1.56f, -4.1f, 0f, -5.66f)
                lineToRelative(-5.66f, 5.66f)
                close()
                moveTo(20f, 2.01f)
                lineTo(4f, 2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(16f)
                verticalLineTo(2.01f)
                close()
                moveTo(10f, 4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveTo(7f, 4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(5f, 16f)
                curveToRelative(-3.31f, 0f, -6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                reflectiveCurveToRelative(6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                close()
            }
        }.build()
        return _LocalLaundryService!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLaundryService: ImageVector? = null
