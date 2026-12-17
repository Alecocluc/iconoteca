package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MicExternalOn: ImageVector
    get() {
        if (_MicExternalOn != null) {
            return _MicExternalOn!!
        }
        _MicExternalOn = ImageVector.Builder(
            name = "MicExternalOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.22f, 7f)
                horizontalLineTo(4.78f)
                curveTo(4.3f, 6.47f, 4f, 5.77f, 4f, 5f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                curveToRelative(0f, 0.77f, -0.3f, 1.47f, -0.78f, 2f)
                close()
                moveToRelative(7.02f, -4.99f)
                curveTo(18.32f, 2.13f, 20f, 4.08f, 20f, 6.16f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(6.09f)
                curveToRelative(0f, -0.96f, -0.64f, -1.86f, -1.58f, -2.05f)
                arcTo(2.01f, 2.01f, 0f, false, false, 14f, 6f)
                verticalLineToRelative(11.84f)
                curveToRelative(0f, 2.08f, -1.68f, 4.03f, -3.76f, 4.15f)
                curveTo(7.92f, 22.13f, 6f, 20.29f, 6f, 18f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.45f)
                lineTo(4.11f, 9.1f)
                curveToRelative(-0.06f, -0.59f, 0.4f, -1.1f, 0.99f, -1.1f)
                horizontalLineToRelative(3.8f)
                curveToRelative(0.59f, 0f, 1.05f, 0.51f, 1f, 1.1f)
                lineToRelative(-0.85f, 8.45f)
                curveToRelative(-0.03f, 0.26f, -0.25f, 0.45f, -0.5f, 0.45f)
                horizontalLineTo(8f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, 2.42f, 1.96f)
                curveToRelative(0.94f, -0.19f, 1.58f, -1.09f, 1.58f, -2.05f)
                verticalLineTo(6f)
                curveToRelative(0f, -2.29f, 1.92f, -4.13f, 4.24f, -3.99f)
                close()
            }
        }.build()
        return _MicExternalOn!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOn: ImageVector? = null
