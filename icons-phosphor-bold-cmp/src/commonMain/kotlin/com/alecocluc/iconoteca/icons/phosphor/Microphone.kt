package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Microphone: ImageVector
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
                moveTo(128f, 172f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, -52f)
                verticalLineTo(64f)
                arcTo(52f, 52f, 0f, false, false, 76f, 64f)
                verticalLineToRelative(56f)
                arcTo(52.06f, 52.06f, 0f, false, false, 128f, 172f)
                close()
                moveTo(100f, 64f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                close()
                moveToRelative(40f, 147.22f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(211.22f)
                arcTo(92.14f, 92.14f, 0f, false, true, 36f, 120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(68f, 68f, 0f, false, false, 136f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcTo(92.14f, 92.14f, 0f, false, true, 140f, 211.22f)
                close()
            }
        }.build()
        return _Microphone!!
    }

@Suppress("ObjectPropertyName")
private var _Microphone: ImageVector? = null
