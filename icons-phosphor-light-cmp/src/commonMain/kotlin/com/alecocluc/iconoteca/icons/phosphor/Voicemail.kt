package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Voicemail: ImageVector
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
                moveTo(200f, 74f)
                arcToRelative(54f, 54f, 0f, false, false, -33.89f, 96f)
                horizontalLineTo(89.89f)
                arcTo(54f, 54f, 0f, true, false, 56f, 182f)
                horizontalLineTo(200f)
                arcToRelative(54f, 54f, 0f, false, false, 0f, -108f)
                close()
                moveTo(14f, 128f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, 42f)
                arcTo(42f, 42f, 0f, false, true, 14f, 128f)
                close()
                moveToRelative(186f, 42f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, -42f)
                arcTo(42f, 42f, 0f, false, true, 200f, 170f)
                close()
            }
        }.build()
        return _Voicemail!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail: ImageVector? = null
