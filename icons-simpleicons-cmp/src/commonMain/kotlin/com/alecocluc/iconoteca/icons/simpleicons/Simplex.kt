package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Simplex: ImageVector
    get() {
        if (_Simplex != null) {
            return _Simplex!!
        }
        _Simplex = ImageVector.Builder(
            name = "Simplex",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.1f, 0f)
                lineToRelative(-4.026f, 4.025f)
                lineTo(8.125f, 0.076f)
                lineTo(6.113f, 2.09f)
                lineToRelative(3.95f, 3.947f)
                lineToRelative(-3.975f, 3.977f)
                lineTo(2.14f, 6.066f)
                lineTo(0.109f, 8.096f)
                lineToRelative(3.948f, 3.947f)
                lineTo(0f, 16.1f)
                lineToRelative(1.975f, 1.972f)
                lineToRelative(4.056f, -4.056f)
                lineToRelative(3.95f, 3.947f)
                lineToRelative(2.029f, -2.027f)
                lineToRelative(-3.95f, -3.95f)
                lineToRelative(3.975f, -3.972f)
                lineToRelative(3.951f, 3.949f)
                lineToRelative(-4.025f, 4.023f)
                verticalLineToRelative(0.002f)
                lineTo(9.947f, 18f)
                lineToRelative(-4.023f, 4.025f)
                lineTo(7.896f, 24f)
                lineToRelative(4.026f, -4.025f)
                lineToRelative(3.95f, 3.949f)
                lineToRelative(2.013f, -2.014f)
                lineToRelative(-3.951f, -3.95f)
                lineToRelative(4.027f, -4.024f)
                lineToRelative(3.95f, 3.949f)
                lineToRelative(2.013f, -2.012f)
                lineToRelative(-3.95f, -3.95f)
                lineTo(24f, 7.899f)
                lineToRelative(-1.975f, -1.972f)
                lineTo(18f, 9.949f)
                lineTo(14.049f, 6f)
                lineToRelative(4.025f, -4.025f)
                close()
            }
        }.build()
        return _Simplex!!
    }

@Suppress("ObjectPropertyName")
private var _Simplex: ImageVector? = null
