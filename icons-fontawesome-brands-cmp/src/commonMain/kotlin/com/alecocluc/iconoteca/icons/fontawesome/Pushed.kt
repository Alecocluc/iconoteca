package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Pushed: ImageVector
    get() {
        if (_Pushed != null) {
            return _Pushed!!
        }
        _Pushed = ImageVector.Builder(
            name = "Pushed",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(415.1f, 111.9f)
                lineToRelative(-98.5f, -9f)
                lineToRelative(14f, -33.4f)
                curveToRelative(10.4f, -23.5f, -10.8f, -40.4f, -28.7f, -37f)
                lineTo(30.6f, 76.9f)
                curveToRelative(-15.1f, 2.7f, -26f, 18.3f, -21.4f, 36.6f)
                lineTo(114.3f, 461.8f)
                curveToRelative(6.5f, 21.3f, 36.7f, 24.2f, 47.7f, 7f)
                lineTo(197.3f, 388f)
                lineTo(432.5f, 156.7f)
                curveToRelative(16.4f, -16.8f, 4.3f, -42.9f, -17.4f, -44.8f)
                close()
                moveTo(305.7f, 53.6f)
                curveToRelative(5.1f, -0.7f, 7.5f, 2.5f, 5.2f, 7.4f)
                lineToRelative(-16.8f, 39.9f)
                lineToRelative(-177.4f, -16.3f)
                lineToRelative(189f, -31f)
                close()
                moveTo(30.8f, 107.9f)
                curveToRelative(-3.1f, -5.1f, 1f, -10f, 6.1f, -9.1f)
                lineToRelative(248.7f, 22.7f)
                lineToRelative(-96.9f, 230.7f)
                lineToRelative(-157.9f, -244.3f)
                close()
                moveTo(144.1f, 456.4f)
                curveToRelative(-2.6f, 4f, -7.9f, 3.1f, -9.4f, -1.2f)
                lineTo(51.6f, 179.7f)
                lineTo(179.3f, 377.3f)
                curveToRelative(-7f, 15f, -35.2f, 79.1f, -35.2f, 79.1f)
                close()
                moveTo(416.9f, 141.9f)
                lineToRelative(-198.7f, 195.4f)
                lineToRelative(89.7f, -213.7f)
                lineToRelative(106.4f, 9.7f)
                curveToRelative(4f, 1.1f, 5.7f, 5.3f, 2.6f, 8.6f)
                close()
            }
        }.build()
        return _Pushed!!
    }

@Suppress("ObjectPropertyName")
private var _Pushed: ImageVector? = null
