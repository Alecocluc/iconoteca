package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Polyline: ImageVector
    get() {
        if (_Polyline != null) {
            return _Polyline!!
        }
        _Polyline = ImageVector.Builder(
            name = "Polyline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.04f, 6.85f)
                lineTo(7.3f, 10f)
                horizontalLineTo(4.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.14f, 0f, 0.27f, -0.02f, 0.39f, -0.05f)
                lineTo(15f, 19.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.75f, 0f, -1.37f, 0.55f, -1.48f, 1.27f)
                lineTo(9f, 14.26f)
                verticalLineTo(11.5f)
                curveToRelative(0f, -0.12f, -0.01f, -0.24f, -0.04f, -0.36f)
                lineTo(11.7f, 8f)
                horizontalLineToRelative(2.8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.12f, 0.01f, 0.24f, 0.04f, 0.35f)
                close()
            }
        }.build()
        return _Polyline!!
    }

@Suppress("ObjectPropertyName")
private var _Polyline: ImageVector? = null
