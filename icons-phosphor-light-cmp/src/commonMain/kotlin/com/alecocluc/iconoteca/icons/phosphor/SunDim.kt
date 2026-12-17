package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SunDim: ImageVector
    get() {
        if (_SunDim != null) {
            return _SunDim!!
        }
        _SunDim = ImageVector.Builder(
            name = "SunDim",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 40f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(68f, 88f)
                arcToRelative(62f, 62f, 0f, true, true, -62f, -62f)
                arcTo(62.07f, 62.07f, 0f, false, true, 190f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(50f, 50f, 0f, true, false, -50f, 50f)
                arcTo(50.06f, 50.06f, 0f, false, false, 178f, 128f)
                close()
                moveTo(59.76f, 68.24f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineToRelative(-8f, -8f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
                moveToRelative(0f, 119.52f)
                lineToRelative(-8f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(8f, -8f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, -8.48f)
                close()
                moveToRelative(136f, -136f)
                lineToRelative(-8f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(8f, -8f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
                moveToRelative(0.48f, 136f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(8f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(40f, 122f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(88f, 88f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-8f)
                arcTo(6f, 6f, 0f, false, false, 128f, 210f)
                close()
                moveToRelative(96f, -88f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _SunDim!!
    }

@Suppress("ObjectPropertyName")
private var _SunDim: ImageVector? = null
