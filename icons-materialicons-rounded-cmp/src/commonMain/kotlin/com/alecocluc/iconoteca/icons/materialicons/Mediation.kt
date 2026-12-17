package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Mediation: ImageVector
    get() {
        if (_Mediation != null) {
            return _Mediation!!
        }
        _Mediation = ImageVector.Builder(
            name = "Mediation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                horizontalLineToRelative(-5.06f)
                arcTo(8.974f, 8.974f, 0f, false, true, 8f, 20.05f)
                arcToRelative(3.003f, 3.003f, 0f, false, true, -3.55f, 2.9f)
                curveToRelative(-1.2f, -0.21f, -2.19f, -1.2f, -2.4f, -2.4f)
                arcTo(2.998f, 2.998f, 0f, false, true, 5f, 17f)
                curveToRelative(0.95f, 0f, 1.78f, 0.45f, 2.33f, 1.14f)
                arcTo(6.969f, 6.969f, 0f, false, false, 10.91f, 13f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(2.996f, 2.996f, 0f, false, true, -3.42f, 1.94f)
                curveToRelative(-1.18f, -0.23f, -2.13f, -1.2f, -2.35f, -2.38f)
                arcTo(3.013f, 3.013f, 0f, false, true, 5f, 9f)
                curveToRelative(1.3f, 0f, 2.4f, 0.84f, 2.82f, 2f)
                horizontalLineToRelative(3.1f)
                curveToRelative(-0.32f, -2.23f, -1.69f, -4.1f, -3.59f, -5.14f)
                curveToRelative(-0.64f, 0.8f, -1.67f, 1.28f, -2.81f, 1.1f)
                curveToRelative(-1.23f, -0.19f, -2.26f, -1.19f, -2.47f, -2.42f)
                arcTo(3.005f, 3.005f, 0f, false, true, 5f, 1f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 2.99f, 2.95f)
                arcTo(8.974f, 8.974f, 0f, false, true, 12.93f, 11f)
                horizontalLineTo(18f)
                verticalLineTo(9.21f)
                curveToRelative(0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f)
                lineToRelative(2.79f, 2.79f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                lineToRelative(-2.79f, 2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.85f, -0.36f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _Mediation!!
    }

@Suppress("ObjectPropertyName")
private var _Mediation: ImageVector? = null
