package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Graphite: ImageVector
    get() {
        if (_Graphite != null) {
            return _Graphite!!
        }
        _Graphite = ImageVector.Builder(
            name = "Graphite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.215f, 0f)
                lineToRelative(-12f, 3.215f)
                lineToRelative(-3.215f, 12f)
                lineTo(8.785f, 24f)
                lineToRelative(12f, -3.215f)
                lineToRelative(3.215f, -12f)
                lineTo(15.215f, 0f)
                close()
                moveToRelative(1.958f, 20.966f)
                horizontalLineTo(6.827f)
                lineTo(1.655f, 12f)
                lineToRelative(5.172f, -8.966f)
                horizontalLineToRelative(10.346f)
                lineTo(22.345f, 12f)
                lineToRelative(-5.172f, 8.966f)
                close()
                moveToRelative(0.68f, -14.823f)
                lineTo(9.86f, 4f)
                lineTo(4.006f, 9.858f)
                lineToRelative(2.14f, 8f)
                lineToRelative(7.995f, 2.141f)
                lineToRelative(5.853f, -5.857f)
                lineToRelative(-2.14f, -8f)
                close()
            }
        }.build()
        return _Graphite!!
    }

@Suppress("ObjectPropertyName")
private var _Graphite: ImageVector? = null
