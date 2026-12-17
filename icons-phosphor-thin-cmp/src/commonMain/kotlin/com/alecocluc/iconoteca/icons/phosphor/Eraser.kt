package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Eraser: ImageVector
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
                moveTo(222.15f, 83.22f)
                lineTo(180.77f, 41.85f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(33.85f, 160.48f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.29f)
                lineToRelative(30.06f, 30.06f)
                arcTo(4f, 4f, 0f, false, false, 66.74f, 220f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(121.66f)
                lineTo(222.15f, 111.51f)
                arcTo(20f, 20f, 0f, false, false, 222.15f, 83.22f)
                close()
                moveTo(110.34f, 212f)
                horizontalLineTo(68.4f)
                lineTo(39.51f, 183.11f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(96f, 109.65f)
                lineTo(154.35f, 168f)
                close()
                moveTo(216.49f, 105.85f)
                lineTo(160f, 162.34f)
                lineTo(101.65f, 104f)
                lineToRelative(56.49f, -56.48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(41.37f, 41.37f)
                arcTo(12f, 12f, 0f, false, true, 216.49f, 105.85f)
                close()
            }
        }.build()
        return _Eraser!!
    }

@Suppress("ObjectPropertyName")
private var _Eraser: ImageVector? = null
