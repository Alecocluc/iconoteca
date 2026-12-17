package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Magic: ImageVector
    get() {
        if (_Magic != null) {
            return _Magic!!
        }
        _Magic = ImageVector.Builder(
            name = "Magic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(29.658f, 29.658f, 0f, false, true, -3.611f, 3.53f)
                arcTo(27.326f, 27.326f, 0f, false, true, 9.729f, 12f)
                curveToRelative(0f, 2.948f, -0.47f, 5.792f, -1.34f, 8.47f)
                arcTo(29.658f, 29.658f, 0f, false, true, 12f, 24f)
                arcToRelative(29.658f, 29.658f, 0f, false, true, 3.611f, -3.53f)
                arcToRelative(27.326f, 27.326f, 0f, false, true, -1.34f, -8.47f)
                curveToRelative(0f, -2.948f, 0.47f, -5.792f, 1.34f, -8.47f)
                arcTo(29.658f, 29.658f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(6.109f, 5.381f)
                arcTo(27.362f, 27.362f, 0f, false, false, 17.3f, 12f)
                curveToRelative(0f, 2.278f, 0.28f, 4.494f, 0.809f, 6.619f)
                arcToRelative(30.696f, 30.696f, 0f, false, true, 4.391f, -2.424f)
                arcTo(13.662f, 13.662f, 0f, false, true, 21.843f, 12f)
                curveToRelative(0f, -1.46f, 0.23f, -2.868f, 0.657f, -4.195f)
                arcToRelative(30.698f, 30.698f, 0f, false, true, -4.391f, -2.424f)
                close()
                moveToRelative(-12.218f, 0f)
                arcTo(30.7f, 30.7f, 0f, false, true, 1.5f, 7.805f)
                curveToRelative(0.427f, 1.327f, 0.657f, 2.736f, 0.657f, 4.195f)
                curveToRelative(0f, 1.46f, -0.23f, 2.868f, -0.657f, 4.195f)
                arcToRelative(30.696f, 30.696f, 0f, false, true, 4.391f, 2.424f)
                curveTo(6.42f, 16.494f, 6.7f, 14.278f, 6.7f, 12f)
                curveToRelative(0f, -2.278f, -0.28f, -4.494f, -0.809f, -6.619f)
                close()
            }
        }.build()
        return _Magic!!
    }

@Suppress("ObjectPropertyName")
private var _Magic: ImageVector? = null
