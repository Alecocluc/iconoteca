package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PersonSimpleWalk: ImageVector
    get() {
        if (_PersonSimpleWalk != null) {
            return _PersonSimpleWalk!!
        }
        _PersonSimpleWalk = ImageVector.Builder(
            name = "PersonSimpleWalk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 78f)
                arcToRelative(30f, 30f, 0f, true, false, -30f, -30f)
                arcTo(30f, 30f, 0f, false, false, 152f, 78f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 152f, 30f)
                close()
                moveToRelative(62f, 114f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                curveToRelative(-34.48f, 0f, -51.06f, -16.75f, -65.7f, -31.52f)
                curveToRelative(-3.47f, -3.51f, -6.75f, -6.82f, -10.15f, -9.78f)
                lineTo(117f, 143.61f)
                lineToRelative(38.52f, 27.51f)
                arcTo(6f, 6f, 0f, false, true, 158f, 176f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(179.09f)
                lineToRelative(-33.92f, -24.23f)
                lineTo(77.5f, 234.39f)
                arcToRelative(6f, 6f, 0f, false, true, -11f, -4.78f)
                lineToRelative(55f, -126.61f)
                curveToRelative(-10.18f, -2.75f, -23.07f, 0f, -38.51f, 8.29f)
                arcToRelative(165.76f, 165.76f, 0f, false, false, -30.92f, 22f)
                arcToRelative(6f, 6f, 0f, false, true, -8.22f, -8.74f)
                arcToRelative(175.4f, 175.4f, 0f, false, true, 33.27f, -23.77f)
                curveToRelative(25.93f, -14f, 47.64f, -14.39f, 62.77f, -1.26f)
                curveToRelative(3.77f, 3.27f, 7.4f, 6.93f, 10.9f, 10.47f)
                curveToRelative(13.62f, 13.75f, 27.69f, 28f, 57.17f, 28f)
                arcTo(6f, 6f, 0f, false, true, 214f, 144f)
                close()
            }
        }.build()
        return _PersonSimpleWalk!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleWalk: ImageVector? = null
