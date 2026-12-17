package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Webcam: ImageVector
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
                moveTo(168f, 104f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 168f, 104f)
                close()
                moveToRelative(-56f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 104f)
                close()
                moveToRelative(112f, 92f)
                horizontalLineTo(140f)
                verticalLineToRelative(-8.87f)
                arcToRelative(84f, 84f, 0f, true, false, -24f, 0f)
                verticalLineTo(196f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(68f, 104f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, 60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 68f, 104f)
                close()
            }
        }.build()
        return _Webcam!!
    }

@Suppress("ObjectPropertyName")
private var _Webcam: ImageVector? = null
