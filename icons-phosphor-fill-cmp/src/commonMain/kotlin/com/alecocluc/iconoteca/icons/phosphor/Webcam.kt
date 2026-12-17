package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Webcam: ImageVector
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
            ) {
                moveTo(160f, 104f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 104f)
                close()
                moveToRelative(72f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                verticalLineTo(183.6f)
                arcToRelative(80f, 80f, 0f, true, true, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(88f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
                moveTo(128f, 152f)
                arcToRelative(48f, 48f, 0f, true, false, -48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 128f, 152f)
                close()
            }
        }.build()
        return _Webcam!!
    }

@Suppress("ObjectPropertyName")
private var _Webcam: ImageVector? = null
