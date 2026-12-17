package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Voicemail28: ImageVector
    get() {
        if (_Voicemail28 != null) {
            return _Voicemail28!!
        }
        _Voicemail28 = ImageVector.Builder(
            name = "Voicemail28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(-9f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 24f)
                horizontalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 26f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 23.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(7.62f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -2.87f, -1.5f)
                horizontalLineToRelative(9f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -2.87f, 1.5f)
                horizontalLineToRelative(-3.26f)
                close()
            }
        }.build()
        return _Voicemail28!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail28: ImageVector? = null
