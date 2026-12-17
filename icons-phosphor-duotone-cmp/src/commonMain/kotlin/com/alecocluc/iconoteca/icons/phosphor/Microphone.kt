package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Microphone: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 64f)
                verticalLineToRelative(64f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineToRelative(0f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                verticalLineTo(64f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, -40f)
                horizontalLineToRelative(0f)
                arcTo(40f, 40f, 0f, false, true, 168f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 176f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, -48f)
                verticalLineTo(64f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                verticalLineToRelative(64f)
                arcTo(48.05f, 48.05f, 0f, false, false, 128f, 176f)
                close()
                moveTo(96f, 64f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                close()
                moveToRelative(40f, 143.6f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(207.6f)
                arcTo(80.11f, 80.11f, 0f, false, true, 48f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(64f, 64f, 0f, false, false, 128f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcTo(80.11f, 80.11f, 0f, false, true, 136f, 207.6f)
                close()
            }
        }.build()
        return _Microphone!!
    }

@Suppress("ObjectPropertyName")
private var _Microphone: ImageVector? = null
