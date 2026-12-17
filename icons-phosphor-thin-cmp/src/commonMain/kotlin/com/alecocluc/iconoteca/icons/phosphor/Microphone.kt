package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Microphone: ImageVector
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
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(64f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineToRelative(64f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 172f)
                close()
                moveTo(92f, 64f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(36f, 36f, 0f, false, true, -72f, 0f)
                close()
                moveToRelative(40f, 139.89f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(203.89f)
                arcTo(76.09f, 76.09f, 0f, false, true, 52f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(68f, 68f, 0f, false, false, 136f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcTo(76.09f, 76.09f, 0f, false, true, 132f, 203.89f)
                close()
            }
        }.build()
        return _Microphone!!
    }

@Suppress("ObjectPropertyName")
private var _Microphone: ImageVector? = null
