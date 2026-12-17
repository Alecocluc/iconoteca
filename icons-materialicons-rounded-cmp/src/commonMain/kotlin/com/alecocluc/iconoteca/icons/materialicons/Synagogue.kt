package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Synagogue: ImageVector
    get() {
        if (_Synagogue != null) {
            return _Synagogue!!
        }
        _Synagogue = ImageVector.Builder(
            name = "Synagogue",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8.94f)
                verticalLineTo(21f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4.89f)
                curveToRelative(0f, -1f, 0.68f, -1.92f, 1.66f, -2.08f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(8.94f)
                arcToRelative(2f, 2f, 0f, false, false, -0.72f, -1.54f)
                lineToRelative(-4f, -3.33f)
                curveToRelative(-0.74f, -0.62f, -1.82f, -0.62f, -2.56f, 0f)
                lineToRelative(-4f, 3.33f)
                curveToRelative(-0.46f, 0.38f, -0.72f, 0.94f, -0.72f, 1.54f)
                close()
                moveTo(13.5f, 10f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(3f, 5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineTo(1f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(21f, 5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2f, 16f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(9f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
