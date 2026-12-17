package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Nightlife: ImageVector
    get() {
        if (_Nightlife != null) {
            return _Nightlife!!
        }
        _Nightlife = ImageVector.Builder(
            name = "Nightlife",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.87f, 5f)
                horizontalLineToRelative(10.26f)
                curveToRelative(0.8f, 0f, 1.28f, 0.89f, 0.83f, 1.55f)
                lineTo(9f, 14f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                lineTo(2.04f, 6.55f)
                curveTo(1.59f, 5.89f, 2.07f, 5f, 2.87f, 5f)
                close()
                moveToRelative(7.23f, 4f)
                lineToRelative(1.4f, -2f)
                horizontalLineTo(4.49f)
                lineToRelative(1.4f, 2f)
                horizontalLineToRelative(4.21f)
                close()
                moveTo(19f, 5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(21.33f, 8f, 20.5f, 8f)
                horizontalLineTo(19f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.84f, -1.64f, 3.28f, -3.54f, 2.95f)
                curveToRelative(-1.21f, -0.21f, -2.2f, -1.2f, -2.41f, -2.41f)
                arcTo(2.995f, 2.995f, 0f, false, true, 16f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _Nightlife!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlife: ImageVector? = null
