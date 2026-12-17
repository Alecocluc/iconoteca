package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Carthrottle: ImageVector
    get() {
        if (_Carthrottle != null) {
            return _Carthrottle!!
        }
        _Carthrottle = ImageVector.Builder(
            name = "Carthrottle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 19.99f)
                horizontalLineToRelative(5.31f)
                lineToRelative(1f, -5.76f)
                horizontalLineToRelative(2.673f)
                lineTo(7.97f, 19.99f)
                horizontalLineToRelative(5.272f)
                lineToRelative(1.037f, -5.76f)
                horizontalLineToRelative(2.824f)
                lineToRelative(-1f, 5.76f)
                horizontalLineToRelative(7.584f)
                lineTo(21.9f, 17.029f)
                lineTo(24f, 4.01f)
                horizontalLineToRelative(-5.16f)
                lineToRelative(-0.987f, 5.647f)
                horizontalLineToRelative(-2.86f)
                lineToRelative(0.936f, -5.647f)
                horizontalLineTo(8.483f)
                lineToRelative(1.724f, 2.749f)
                lineToRelative(-0.487f, 2.898f)
                horizontalLineTo(6.996f)
                lineToRelative(0.9f, -5.647f)
                horizontalLineTo(0.35f)
                lineToRelative(1.76f, 2.774f)
                close()
            }
        }.build()
        return _Carthrottle!!
    }

@Suppress("ObjectPropertyName")
private var _Carthrottle: ImageVector? = null
