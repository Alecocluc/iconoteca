package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Pinch: ImageVector
    get() {
        if (_Pinch != null) {
            return _Pinch!!
        }
        _Pinch = ImageVector.Builder(
            name = "Pinch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.18f, 15.4f)
                lineTo(22.1f, 23f)
                horizontalLineToRelative(-9f)
                lineTo(8f, 17.62f)
                lineToRelative(1.22f, -1.23f)
                lineToRelative(3.78f, 0.85f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.38f)
                lineToRelative(5.8f, 2.9f)
                close()
                moveTo(6f, 2.5f)
                verticalLineTo(1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(9.5f)
                verticalLineTo(3.56f)
                lineTo(3.56f, 9.5f)
                horizontalLineTo(6f)
                verticalLineTo(11f)
                horizontalLineTo(1f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.44f)
                lineTo(8.44f, 2.5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Pinch!!
    }

@Suppress("ObjectPropertyName")
private var _Pinch: ImageVector? = null
