package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Webcam: ImageVector
    get() {
        if (_Webcam != null) {
            return _Webcam!!
        }
        _Webcam = ImageVector.Builder(
            name = "Webcam",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(72f, 72f, 0f, true, false, 72f, 72f)
                arcTo(72f, 72f, 0f, false, false, 128f, 32f)
                close()
                moveToRelative(0f, 104f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 104f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 168f, 104f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 104f)
                close()
                moveToRelative(120f, 96f)
                horizontalLineTo(136f)
                verticalLineTo(183.6f)
                arcToRelative(80f, 80f, 0f, true, false, -16f, 0f)
                verticalLineTo(200f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(64f, 104f)
                arcToRelative(64f, 64f, 0f, true, true, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 64f, 104f)
                close()
            }
        }.build()
        return _Webcam!!
    }

@Suppress("ObjectPropertyName")
private var _Webcam: ImageVector? = null
