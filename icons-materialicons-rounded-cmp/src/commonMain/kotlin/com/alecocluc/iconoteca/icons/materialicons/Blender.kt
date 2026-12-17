package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Blender: ImageVector
    get() {
        if (_Blender != null) {
            return _Blender!!
        }
        _Blender = ImageVector.Builder(
            name = "Blender",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.13f, 15.13f)
                lineToRelative(1.69f, -10.98f)
                curveToRelative(0.1f, -0.6f, -0.37f, -1.15f, -0.99f, -1.15f)
                horizontalLineTo(14f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.23f)
                lineToRelative(0.64f, 4.13f)
                curveTo(6.74f, 16.05f, 6f, 17.43f, 6f, 19f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.57f, -0.74f, -2.95f, -1.87f, -3.87f)
                close()
                moveTo(5f, 9f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.31f)
                lineToRelative(0.62f, 4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7f, 10f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(2.29f, -5f)
                horizontalLineTo(9.72f)
                lineTo(8.33f, 5f)
                horizontalLineToRelative(7.34f)
                lineToRelative(-1.38f, 9f)
                close()
            }
        }.build()
        return _Blender!!
    }

@Suppress("ObjectPropertyName")
private var _Blender: ImageVector? = null
