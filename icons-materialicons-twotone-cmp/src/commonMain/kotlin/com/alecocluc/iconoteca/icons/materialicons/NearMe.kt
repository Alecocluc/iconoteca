package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NearMe: ImageVector
    get() {
        if (_NearMe != null) {
            return _NearMe!!
        }
        _NearMe = ImageVector.Builder(
            name = "NearMe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(11.39f, 12.61f)
                lineToRelative(0.32f, 0.83f)
                lineToRelative(1.32f, 3.42f)
                lineToRelative(4.24f, -10.13f)
                lineToRelative(-10.13f, 4.24f)
                lineToRelative(3.42f, 1.33f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3f, 11.51f)
                lineToRelative(6.84f, 2.65f)
                lineTo(12.48f, 21f)
                horizontalLineToRelative(0.98f)
                lineTo(21f, 3f)
                lineTo(3f, 10.53f)
                verticalLineToRelative(0.98f)
                close()
                moveToRelative(14.27f, -4.78f)
                lineToRelative(-4.24f, 10.13f)
                lineToRelative(-1.32f, -3.42f)
                lineToRelative(-0.32f, -0.83f)
                lineToRelative(-0.82f, -0.32f)
                lineToRelative(-3.43f, -1.33f)
                lineToRelative(10.13f, -4.23f)
                close()
            }
        }.build()
        return _NearMe!!
    }

@Suppress("ObjectPropertyName")
private var _NearMe: ImageVector? = null
