package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Httpie: ImageVector
    get() {
        if (_Httpie != null) {
            return _Httpie!!
        }
        _Httpie = ImageVector.Builder(
            name = "Httpie",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.28f, 0f)
                curveTo(4.4f, 0f, 1.992f, 2.279f, 1.933f, 5.155f)
                arcToRelative(5.263f, 5.263f, 0f, false, false, 5.26f, 5.358f)
                horizontalLineToRelative(4.223f)
                arcToRelative(0.306f, 0.306f, 0f, false, true, 0.122f, 0.584f)
                lineToRelative(-6.47f, 2.835f)
                arcToRelative(5.263f, 5.263f, 0f, false, false, -3.135f, 4.85f)
                curveTo(1.953f, 21.683f, 4.368f, 24f, 7.273f, 24f)
                horizontalLineToRelative(2.212f)
                curveToRelative(2.922f, 0f, 5.357f, -2.345f, 5.35f, -5.267f)
                arcToRelative(5.263f, 5.263f, 0f, false, false, -3.29f, -4.867f)
                arcToRelative(0.303f, 0.303f, 0f, false, true, -0.007f, -0.556f)
                lineToRelative(7.402f, -3.246f)
                arcToRelative(5.263f, 5.263f, 0f, false, false, 3.128f, -4.846f)
                curveTo(22.047f, 2.317f, 19.626f, 0.003f, 16.724f, 0.003f)
                close()
            }
        }.build()
        return _Httpie!!
    }

@Suppress("ObjectPropertyName")
private var _Httpie: ImageVector? = null
