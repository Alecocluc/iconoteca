package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SunDim: ImageVector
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
                moveTo(124f, 40f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(64f, 88f)
                arcToRelative(60f, 60f, 0f, true, true, -60f, -60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 188f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(52f, 52f, 0f, true, false, -52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, false, 180f, 128f)
                close()
                moveTo(61.17f, 66.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineToRelative(-8f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                close()
                moveToRelative(0f, 122.34f)
                lineToRelative(-8f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(8f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
                moveToRelative(136f, -136f)
                lineToRelative(-8f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(8f, -8f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                close()
                moveToRelative(-2.34f, 136f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(8f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
                moveTo(40f, 124f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(88f, 88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-8f)
                arcTo(4f, 4f, 0f, false, false, 128f, 212f)
                close()
                moveToRelative(96f, -88f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _SunDim!!
    }

@Suppress("ObjectPropertyName")
private var _SunDim: ImageVector? = null
