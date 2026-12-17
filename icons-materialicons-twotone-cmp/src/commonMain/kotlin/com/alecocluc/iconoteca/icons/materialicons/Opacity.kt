package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Opacity: ImageVector
    get() {
        if (_Opacity != null) {
            return _Opacity!!
        }
        _Opacity = ImageVector.Builder(
            name = "Opacity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.24f, 9.65f)
                lineTo(12f, 5.27f)
                lineTo(7.76f, 9.6f)
                curveTo(6.62f, 10.73f, 6.01f, 12f, 6f, 14f)
                horizontalLineToRelative(12f)
                curveToRelative(-0.01f, -2f, -0.62f, -3.23f, -1.76f, -4.35f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.66f, 8f)
                lineTo(12f, 2.35f)
                lineTo(6.34f, 8f)
                arcTo(8.02f, 8.02f, 0f, false, false, 4f, 13.64f)
                curveToRelative(0f, 2f, 0.78f, 4.11f, 2.34f, 5.67f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, 11.32f, 0f)
                curveToRelative(1.56f, -1.56f, 2.34f, -3.67f, 2.34f, -5.67f)
                reflectiveCurveTo(19.22f, 9.56f, 17.66f, 8f)
                close()
                moveTo(6f, 14f)
                curveToRelative(0.01f, -2f, 0.62f, -3.27f, 1.76f, -4.4f)
                lineTo(12f, 5.27f)
                lineToRelative(4.24f, 4.38f)
                curveTo(17.38f, 10.77f, 17.99f, 12f, 18f, 14f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Opacity!!
    }

@Suppress("ObjectPropertyName")
private var _Opacity: ImageVector? = null
