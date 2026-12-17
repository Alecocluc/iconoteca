package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Voicemail: ImageVector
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
                moveTo(200f, 76f)
                arcToRelative(52f, 52f, 0f, false, false, -27.66f, 96f)
                horizontalLineTo(83.66f)
                arcTo(52f, 52f, 0f, true, false, 56f, 180f)
                horizontalLineTo(200f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
                moveTo(12f, 128f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 12f, 128f)
                close()
                moveToRelative(188f, 44f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 200f, 172f)
                close()
            }
        }.build()
        return _Voicemail!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail: ImageVector? = null
