package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Webcam: ImageVector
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
                moveTo(166f, 104f)
                arcToRelative(38f, 38f, 0f, true, false, -38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 166f, 104f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 102f, 104f)
                close()
                moveToRelative(122f, 98f)
                horizontalLineTo(134f)
                verticalLineTo(181.75f)
                arcToRelative(78f, 78f, 0f, true, false, -12f, 0f)
                verticalLineTo(202f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(62f, 104f)
                arcToRelative(66f, 66f, 0f, true, true, 66f, 66f)
                arcTo(66.08f, 66.08f, 0f, false, true, 62f, 104f)
                close()
            }
        }.build()
        return _Webcam!!
    }

@Suppress("ObjectPropertyName")
private var _Webcam: ImageVector? = null
