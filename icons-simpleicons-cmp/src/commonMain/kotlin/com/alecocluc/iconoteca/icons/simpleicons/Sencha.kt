package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sencha: ImageVector
    get() {
        if (_Sencha != null) {
            return _Sencha!!
        }
        _Sencha = ImageVector.Builder(
            name = "Sencha",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.287f, 24f)
                curveToRelative(0.458f, -1.221f, 0.917f, -1.532f, 0.917f, -2.442f)
                curveToRelative(0f, -1.452f, -0.878f, -2.8f, -2.237f, -3.434f)
                lineToRelative(-5.831f, -2.813f)
                curveTo(5.211f, 13.85f, 3.392f, 10.97f, 3.392f, 7.797f)
                curveToRelative(0f, -3.23f, 1.867f, -6.133f, 4.871f, -7.576f)
                lineTo(8.712f, 0f)
                curveTo(8.129f, 0.674f, 7.796f, 1.532f, 7.796f, 2.44f)
                curveToRelative(0f, 1.453f, 0.878f, 2.801f, 2.237f, 3.435f)
                lineToRelative(5.831f, 2.813f)
                curveToRelative(2.926f, 1.462f, 4.744f, 4.342f, 4.744f, 7.514f)
                curveToRelative(0f, 3.23f, -1.867f, 6.133f, -4.871f, 7.577f)
                lineTo(15.287f, 24f)
            }
        }.build()
        return _Sencha!!
    }

@Suppress("ObjectPropertyName")
private var _Sencha: ImageVector? = null
