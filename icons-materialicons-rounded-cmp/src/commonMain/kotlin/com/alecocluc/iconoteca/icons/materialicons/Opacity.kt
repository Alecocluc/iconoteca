package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Opacity: ImageVector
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
            ) {
                moveTo(17.65f, 7.56f)
                lineTo(12.7f, 2.69f)
                curveToRelative(-0.39f, -0.38f, -1.01f, -0.38f, -1.4f, 0f)
                lineTo(6.35f, 7.56f)
                curveTo(4.9f, 8.99f, 4f, 10.96f, 4f, 13.13f)
                curveTo(4f, 17.48f, 7.58f, 21f, 12f, 21f)
                reflectiveCurveToRelative(8f, -3.52f, 8f, -7.87f)
                curveToRelative(0f, -2.17f, -0.9f, -4.14f, -2.35f, -5.57f)
                close()
                moveToRelative(-9.9f, 1.43f)
                lineTo(12f, 4.81f)
                lineToRelative(4.25f, 4.18f)
                curveToRelative(0.88f, 0.87f, 2.04f, 2.59f, 1.67f, 5.01f)
                horizontalLineTo(6.07f)
                curveToRelative(-0.37f, -2.42f, 0.8f, -4.15f, 1.68f, -5.01f)
                close()
            }
        }.build()
        return _Opacity!!
    }

@Suppress("ObjectPropertyName")
private var _Opacity: ImageVector? = null
