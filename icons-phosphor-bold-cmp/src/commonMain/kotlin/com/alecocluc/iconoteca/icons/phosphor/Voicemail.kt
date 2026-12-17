package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Voicemail: ImageVector
    get() {
        if (_Voicemail != null) {
            return _Voicemail!!
        }
        _Voicemail = ImageVector.Builder(
            name = "Voicemail",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 68f)
                arcToRelative(60f, 60f, 0f, false, false, -48f, 96f)
                horizontalLineTo(108f)
                arcToRelative(60f, 60f, 0f, true, false, -48f, 24f)
                horizontalLineTo(196f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, -120f)
                close()
                moveTo(24f, 128f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, 36f)
                arcTo(36f, 36f, 0f, false, true, 24f, 128f)
                close()
                moveToRelative(172f, 36f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 196f, 164f)
                close()
            }
        }.build()
        return _Voicemail!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail: ImageVector? = null
