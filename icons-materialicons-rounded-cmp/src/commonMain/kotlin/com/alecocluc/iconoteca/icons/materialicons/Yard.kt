package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Yard: ImageVector
    get() {
        if (_Yard != null) {
            return _Yard!!
        }
        _Yard = ImageVector.Builder(
            name = "Yard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(8f, 8.22f)
                arcToRelative(1.562f, 1.562f, 0f, false, true, 2.45f, -1.28f)
                lineToRelative(-0.01f, -0.12f)
                curveToRelative(0f, -0.86f, 0.7f, -1.56f, 1.56f, -1.56f)
                reflectiveCurveToRelative(1.56f, 0.7f, 1.56f, 1.56f)
                lineToRelative(-0.01f, 0.12f)
                arcTo(1.562f, 1.562f, 0f, false, true, 16f, 8.22f)
                curveToRelative(0f, 0.62f, -0.37f, 1.16f, -0.89f, 1.4f)
                curveToRelative(0.52f, 0.25f, 0.89f, 0.79f, 0.89f, 1.41f)
                curveToRelative(0f, 0.86f, -0.7f, 1.56f, -1.56f, 1.56f)
                curveToRelative(-0.33f, 0f, -0.64f, -0.11f, -0.89f, -0.28f)
                lineToRelative(0.01f, 0.12f)
                curveToRelative(0f, 0.86f, -0.7f, 1.56f, -1.56f, 1.56f)
                reflectiveCurveToRelative(-1.56f, -0.7f, -1.56f, -1.56f)
                lineToRelative(0.01f, -0.12f)
                arcTo(1.562f, 1.562f, 0f, false, true, 8f, 11.03f)
                curveToRelative(0f, -0.62f, 0.37f, -1.16f, 0.89f, -1.4f)
                curveTo(8.37f, 9.38f, 8f, 8.84f, 8f, 8.22f)
                close()
                moveTo(12f, 19f)
                curveToRelative(-2.83f, 0f, -5.21f, -1.97f, -5.84f, -4.61f)
                curveToRelative(-0.18f, -0.74f, 0.49f, -1.4f, 1.23f, -1.23f)
                curveTo(10.03f, 13.79f, 12f, 16.17f, 12f, 19f)
                curveToRelative(0f, -2.83f, 1.97f, -5.21f, 4.61f, -5.84f)
                curveToRelative(0.74f, -0.18f, 1.4f, 0.49f, 1.23f, 1.23f)
                arcTo(6.015f, 6.015f, 0f, false, true, 12f, 19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.44f, 9.62f)
                arcToRelative(1.56f, 1.56f, 0f, true, false, 3.12f, 0f)
                arcToRelative(1.56f, 1.56f, 0f, true, false, -3.12f, 0f)
                close()
            }
        }.build()
        return _Yard!!
    }

@Suppress("ObjectPropertyName")
private var _Yard: ImageVector? = null
