package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Tapas: ImageVector
    get() {
        if (_Tapas != null) {
            return _Tapas!!
        }
        _Tapas = ImageVector.Builder(
            name = "Tapas",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 10f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.86f, 1.28f, 3.41f, 3f, 3.86f)
                verticalLineTo(21f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-7.14f)
                curveToRelative(1.72f, -0.45f, 3f, -2f, 3f, -3.86f)
                close()
                moveToRelative(-2f, -7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                close()
                moveTo(9.86f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.86f)
                curveToRelative(1.31f, 0f, 2.5f, -0.94f, 2.63f, -2.24f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 3f)
                horizontalLineTo(8f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.14f)
                curveToRelative(-1.31f, 0f, -2.5f, 0.94f, -2.63f, 2.24f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.14f)
                curveToRelative(-1.31f, 0f, -2.5f, 0.94f, -2.63f, 2.24f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.49f, -2.76f)
                curveTo(12.36f, 9.94f, 11.17f, 9f, 9.86f, 9f)
                close()
            }
        }.build()
        return _Tapas!!
    }

@Suppress("ObjectPropertyName")
private var _Tapas: ImageVector? = null
