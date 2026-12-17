package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VoiceChat: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 17.17f)
                lineTo(5.17f, 16f)
                horizontalLineTo(20f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(13.17f)
                close()
                moveTo(7f, 7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2.4f)
                lineTo(17f, 7f)
                verticalLineToRelative(6f)
                lineToRelative(-3f, -2.4f)
                verticalLineTo(13f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                close()
            }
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
                moveToRelative(0f, 14f)
                horizontalLineTo(5.17f)
                lineTo(4f, 17.17f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-6f, -5.4f)
                lineToRelative(3f, 2.4f)
                verticalLineTo(7f)
                lineToRelative(-3f, 2.4f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _VoiceChat!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceChat: ImageVector? = null
