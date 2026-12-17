package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Webcam: ImageVector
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
                moveTo(164f, 104f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 164f, 104f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 104f)
                close()
                moveTo(224f, 204f)
                horizontalLineTo(132f)
                verticalLineTo(179.89f)
                arcToRelative(76f, 76f, 0f, true, false, -8f, 0f)
                verticalLineTo(204f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(60f, 104f)
                arcToRelative(68f, 68f, 0f, true, true, 68f, 68f)
                arcTo(68.07f, 68.07f, 0f, false, true, 60f, 104f)
                close()
            }
        }.build()
        return _Webcam!!
    }

@Suppress("ObjectPropertyName")
private var _Webcam: ImageVector? = null
