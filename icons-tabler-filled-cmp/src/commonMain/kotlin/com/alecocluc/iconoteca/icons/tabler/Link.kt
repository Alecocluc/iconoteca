package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.707f, 8.293f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.414f)
                lineToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -1.414f, -1.414f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.414f, 0f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.242f, 4.757f)
                curveToRelative(2.343f, 2.344f, 2.342f, 6.143f, -0.052f, 8.534f)
                lineToRelative(-0.534f, 0.464f)
                arcToRelative(1f, 1f, 0f, true, true, -1.312f, -1.51f)
                lineToRelative(0.483f, -0.416f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.657f)
                curveToRelative(-1.562f, -1.563f, -4.095f, -1.563f, -5.607f, -0.054f)
                lineToRelative(-0.463f, 0.536f)
                arcToRelative(1f, 1f, 0f, true, true, -1.514f, -1.308f)
                lineToRelative(0.513f, -0.59f)
                arcToRelative(6f, 6f, 0f, false, true, 8.486f, 0.001f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 10.338f)
                arcToRelative(1f, 1f, 0f, false, true, -0.088f, 1.411f)
                lineToRelative(-0.483f, 0.425f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, 0f, 5.649f)
                arcToRelative(4.064f, 4.064f, 0f, false, false, 5.678f, 0.038f)
                lineToRelative(0.34f, -0.458f)
                arcToRelative(1f, 1f, 0f, true, true, 1.606f, 1.194f)
                lineToRelative(-0.397f, 0.534f)
                lineToRelative(-0.1f, 0.114f)
                arcToRelative(6.07f, 6.07f, 0f, false, true, -8.533f, 0f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -1.773f, -4.247f)
                curveToRelative(0f, -1.595f, 0.638f, -3.124f, 1.814f, -4.284f)
                lineToRelative(0.524f, -0.463f)
                arcToRelative(1f, 1f, 0f, false, true, 1.411f, 0.087f)
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
