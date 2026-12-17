package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VoiceChat: ImageVector
    get() {
        if (_VoiceChat != null) {
            return _VoiceChat!!
        }
        _VoiceChat = ImageVector.Builder(
            name = "VoiceChat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-3.62f, 10.7f)
                lineTo(14f, 10.8f)
                verticalLineTo(13f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2.2f)
                lineToRelative(2.38f, -1.9f)
                arcToRelative(0.998f, 0.998f, 0f, false, true, 1.62f, 0.78f)
                verticalLineToRelative(3.84f)
                curveToRelative(0f, 0.84f, -0.97f, 1.3f, -1.62f, 0.78f)
                close()
            }
        }.build()
        return _VoiceChat!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceChat: ImageVector? = null
