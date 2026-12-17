package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Eraser: ImageVector
    get() {
        if (_Eraser != null) {
            return _Eraser!!
        }
        _Eraser = ImageVector.Builder(
            name = "Eraser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.57f, 81.81f)
                lineTo(182.19f, 40.43f)
                arcToRelative(22f, 22f, 0f, false, false, -31.12f, 0f)
                lineTo(32.43f, 159.07f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, 31.11f)
                lineTo(62.5f, 220.24f)
                arcTo(6f, 6f, 0f, false, false, 66.74f, 222f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(126.49f)
                lineToRelative(97.08f, -97.08f)
                arcTo(22f, 22f, 0f, false, false, 223.57f, 81.81f)
                close()
                moveTo(109.51f, 210f)
                horizontalLineTo(69.22f)
                lineToRelative(-28.3f, -28.3f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -14.15f)
                lineTo(96f, 112.48f)
                lineTo(151.52f, 168f)
                close()
                moveTo(215.08f, 104.44f)
                lineTo(160f, 159.51f)
                lineTo(104.48f, 104f)
                lineToRelative(55.08f, -55.07f)
                arcToRelative(10f, 10f, 0f, false, true, 14.14f, 0f)
                lineToRelative(41.38f, 41.37f)
                arcTo(10f, 10f, 0f, false, true, 215.08f, 104.44f)
                close()
            }
        }.build()
        return _Eraser!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser: ImageVector? = null
