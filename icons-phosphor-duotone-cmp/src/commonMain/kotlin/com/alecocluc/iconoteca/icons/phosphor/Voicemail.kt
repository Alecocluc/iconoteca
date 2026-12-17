package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Voicemail: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 128f)
                arcTo(48f, 48f, 0f, true, true, 56f, 80f)
                arcTo(48f, 48f, 0f, false, true, 104f, 128f)
                close()
                moveToRelative(96f, -48f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48f, 48f, 0f, false, false, 200f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 72f)
                arcToRelative(56f, 56f, 0f, false, false, -39.14f, 96f)
                horizontalLineTo(95.14f)
                arcTo(56f, 56f, 0f, true, false, 56f, 184f)
                horizontalLineTo(200f)
                arcToRelative(56f, 56f, 0f, false, false, 0f, -112f)
                close()
                moveTo(16f, 128f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, 40f)
                arcTo(40f, 40f, 0f, false, true, 16f, 128f)
                close()
                moveToRelative(184f, 40f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 200f, 168f)
                close()
            }
        }.build()
        return _Voicemail!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail: ImageVector? = null
