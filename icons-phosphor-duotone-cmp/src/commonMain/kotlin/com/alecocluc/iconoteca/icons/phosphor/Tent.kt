package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tent: ImageVector
    get() {
        if (_Tent != null) {
            return _Tent!!
        }
        _Tent = ImageVector.Builder(
            name = "Tent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 200f)
                horizontalLineTo(8f)
                lineTo(72f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.31f, 196.75f)
                lineToRelative(-64f, -144f)
                arcTo(8f, 8f, 0f, false, false, 184f, 48f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -7.27f, 4.69f)
                arcToRelative(0.21f, 0.21f, 0f, false, false, 0f, 0.06f)
                lineToRelative(0f, 0.12f)
                lineToRelative(0f, 0f)
                lineTo(0.69f, 196.75f)
                arcTo(8f, 8f, 0f, false, false, 8f, 208f)
                horizontalLineTo(248f)
                arcToRelative(8f, 8f, 0f, false, false, 7.31f, -11.25f)
                close()
                moveTo(64f, 192f)
                horizontalLineTo(20.31f)
                lineTo(64f, 93.7f)
                close()
                moveToRelative(16f, 0f)
                verticalLineTo(93.7f)
                lineTo(123.69f, 192f)
                close()
                moveToRelative(61.2f, 0f)
                lineTo(84.31f, 64f)
                horizontalLineTo(178.8f)
                lineToRelative(56.89f, 128f)
                close()
            }
        }.build()
        return _Tent!!
    }

@Suppress("ObjectPropertyName")
private var _Tent: ImageVector? = null
