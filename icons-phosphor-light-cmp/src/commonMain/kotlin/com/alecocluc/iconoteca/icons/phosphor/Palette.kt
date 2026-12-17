package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Palette: ImageVector
    get() {
        if (_Palette != null) {
            return _Palette!!
        }
        _Palette = ImageVector.Builder(
            name = "Palette",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199.37f, 55.31f)
                arcTo(101.32f, 101.32f, 0f, false, false, 128f, 26f)
                horizontalLineToRelative(-1f)
                arcTo(102f, 102f, 0f, false, false, 26f, 128f)
                curveToRelative(0f, 42.09f, 26.07f, 77.44f, 68f, 92.26f)
                arcTo(30.21f, 30.21f, 0f, false, false, 104.11f, 222f)
                arcTo(30.06f, 30.06f, 0f, false, false, 134f, 192f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineToRelative(46.21f)
                arcToRelative(29.82f, 29.82f, 0f, false, false, 29.25f, -23.31f)
                arcTo(102.71f, 102.71f, 0f, false, false, 230f, 127.11f)
                arcTo(101.25f, 101.25f, 0f, false, false, 199.37f, 55.31f)
                close()
                moveTo(215.76f, 148f)
                arcToRelative(17.89f, 17.89f, 0f, false, true, -17.55f, 14f)
                horizontalLineTo(152f)
                arcToRelative(30f, 30f, 0f, false, false, -30f, 30f)
                arcToRelative(18f, 18f, 0f, false, true, -24f, 17f)
                curveTo(61f, 195.86f, 38f, 164.85f, 38f, 128f)
                arcToRelative(90f, 90f, 0f, false, true, 89.07f, -90f)
                horizontalLineTo(128f)
                arcToRelative(90.34f, 90.34f, 0f, false, true, 90f, 89.22f)
                arcTo(90.46f, 90.46f, 0f, false, true, 215.76f, 148f)
                close()
                moveTo(138f, 76f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 76f)
                close()
                moveTo(94f, 100f)
                arcTo(10f, 10f, 0f, true, true, 84f, 90f)
                arcTo(10f, 10f, 0f, false, true, 94f, 100f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 94f, 156f)
                close()
                moveToRelative(88f, -56f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 182f, 100f)
                close()
            }
        }.build()
        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null
