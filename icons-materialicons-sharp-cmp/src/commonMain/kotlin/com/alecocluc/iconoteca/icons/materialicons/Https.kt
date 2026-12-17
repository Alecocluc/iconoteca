package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Https: ImageVector
    get() {
        if (_Https != null) {
            return _Https!!
        }
        _Https = ImageVector.Builder(
            name = "Https",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6.21f)
                curveToRelative(0f, -2.61f, -1.91f, -4.94f, -4.51f, -5.19f)
                arcTo(5.008f, 5.008f, 0f, false, false, 7f, 6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                close()
                moveToRelative(-8f, 9f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveTo(9f, 8f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Https!!
    }

@Suppress("ObjectPropertyName")
private var _Https: ImageVector? = null
