package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Wash: ImageVector
    get() {
        if (_Wash != null) {
            return _Wash!!
        }
        _Wash = ImageVector.Builder(
            name = "Wash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.12f, 5f)
                lineTo(1f, 12.68f)
                verticalLineTo(23f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(9f)
                verticalLineTo(17f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineTo(10f)
                horizontalLineTo(8.86f)
                lineToRelative(1.88f, -3.3f)
                lineTo(9.12f, 5f)
                close()
                moveToRelative(4.38f, 4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.84f, -1.5f, -2.5f, -1.5f, -2.5f)
                reflectiveCurveTo(12f, 6.66f, 12f, 7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(5f, -8f)
                reflectiveCurveTo(16f, 3.83f, 16f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                curveTo(21f, 3.83f, 18.5f, 1f, 18.5f, 1f)
                close()
            }
        }.build()
        return _Wash!!
    }

@Suppress("ObjectPropertyName")
private var _Wash: ImageVector? = null
