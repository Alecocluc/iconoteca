package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Satellite: ImageVector
    get() {
        if (_Satellite != null) {
            return _Satellite!!
        }
        _Satellite = ImageVector.Builder(
            name = "Satellite",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                moveToRelative(-4f, -0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.117f, -1.993f)
                lineToRelative(0.117f, -0.007f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.493f, -1.356f)
                lineToRelative(0.007f, -0.144f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                moveToRelative(-13.829f, -2.087f)
                lineToRelative(4f, 4.001f)
                quadToRelative(0.212f, 0.212f, 0.445f, 0.384f)
                lineToRelative(-0.909f, 0.91f)
                arcToRelative(1f, 1f, 0f, false, true, -1.414f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.415f)
                close()
                moveToRelative(5.243f, -8.413f)
                lineToRelative(5.586f, 5.586f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.828f)
                lineToRelative(-0.586f, 0.585f)
                lineToRelative(0.793f, 0.794f)
                arcToRelative(1f, 1f, 0f, false, true, -1.414f, 1.414f)
                lineToRelative(-0.793f, -0.794f)
                lineToRelative(-0.586f, 0.587f)
                arcToRelative(2f, 2f, 0f, false, true, -2.828f, 0f)
                lineToRelative(-5.586f, -5.586f)
                arcToRelative(2f, 2f, 0f, false, true, -0.18f, -2.618f)
                lineToRelative(0.127f, -0.152f)
                lineToRelative(0.053f, -0.058f)
                lineToRelative(2.586f, -2.586f)
                arcToRelative(2f, 2f, 0f, false, true, 2.828f, 0f)
                moveToRelative(5.293f, -0.707f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.414f)
                lineToRelative(-0.908f, 0.91f)
                arcToRelative(4f, 4f, 0f, false, false, -0.384f, -0.445f)
                lineToRelative(-4.001f, -4f)
                lineToRelative(0.879f, -0.88f)
                arcToRelative(1f, 1f, 0f, false, true, 1.414f, 0f)
            }
        }.build()
        return _Satellite!!
    }

@Suppress("ObjectPropertyName")
private var _Satellite: ImageVector? = null
