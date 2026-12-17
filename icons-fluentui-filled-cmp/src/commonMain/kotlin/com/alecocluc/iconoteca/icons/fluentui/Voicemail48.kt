package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Voicemail48: ImageVector
    get() {
        if (_Voicemail48 != null) {
            return _Voicemail48!!
        }
        _Voicemail48 = ImageVector.Builder(
            name = "Voicemail48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 24f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(32f, 20.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(8.25f, 8f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 38.1f, 5.9f, 40f, 8.25f, 40f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 40f, 44f, 38.1f, 44f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(44f, 9.9f, 42.1f, 8f, 39.75f, 8f)
                horizontalLineTo(8.25f)
                close()
                moveToRelative(12.62f, 12.5f)
                arcTo(6f, 6f, 0f, true, true, 16f, 18f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, true, true, -4.87f, 2.5f)
                horizontalLineToRelative(-6.26f)
                close()
            }
        }.build()
        return _Voicemail48!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail48: ImageVector? = null
