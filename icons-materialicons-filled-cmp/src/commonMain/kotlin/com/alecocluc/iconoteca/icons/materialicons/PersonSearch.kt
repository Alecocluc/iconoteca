package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PersonSearch: ImageVector
    get() {
        if (_PersonSearch != null) {
            return _PersonSearch!!
        }
        _PersonSearch = ImageVector.Builder(
            name = "PersonSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.35f, 14.01f)
                curveTo(7.62f, 13.91f, 2f, 15.27f, 2f, 18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9.54f)
                curveToRelative(-2.47f, -2.76f, -1.23f, -5.89f, -1.19f, -5.99f)
                close()
                moveToRelative(9.08f, 4.01f)
                curveToRelative(0.36f, -0.59f, 0.57f, -1.28f, 0.57f, -2.02f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                curveToRelative(0.74f, 0f, 1.43f, -0.22f, 2.02f, -0.57f)
                lineTo(20.59f, 22f)
                lineTo(22f, 20.59f)
                lineToRelative(-2.57f, -2.57f)
                close()
                moveTo(16f, 18f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _PersonSearch!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSearch: ImageVector? = null
