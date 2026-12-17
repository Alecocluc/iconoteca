package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Microphone: ImageVector
    get() {
        if (_Microphone != null) {
            return _Microphone!!
        }
        _Microphone = ImageVector.Builder(
            name = "Microphone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 174f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, 46f, -46f)
                verticalLineTo(64f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                verticalLineToRelative(64f)
                arcTo(46.06f, 46.06f, 0f, false, false, 128f, 174f)
                close()
                moveTo(94f, 64f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(34f, 34f, 0f, false, true, -68f, 0f)
                close()
                moveToRelative(40f, 141.75f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(205.75f)
                arcTo(78.09f, 78.09f, 0f, false, true, 50f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(66f, 66f, 0f, false, false, 132f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcTo(78.09f, 78.09f, 0f, false, true, 134f, 205.75f)
                close()
            }
        }.build()
        return _Microphone!!
    }

@Suppress("ObjectPropertyName")
private var _Microphone: ImageVector? = null
