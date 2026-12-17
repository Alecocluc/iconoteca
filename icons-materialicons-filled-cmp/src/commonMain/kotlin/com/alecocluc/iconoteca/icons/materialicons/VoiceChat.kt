package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.VoiceChat: ImageVector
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
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(6f)
                lineToRelative(-2f, 2f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(8.5f, 7f)
                horizontalLineTo(10f)
                verticalLineToRelative(6f)
                horizontalLineTo(8.5f)
                close()
                moveTo(6f, 9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8f, -2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(14f)
                close()
                moveToRelative(2.5f, 2f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _VoiceChat!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceChat: ImageVector? = null
