package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Voicemail20: ImageVector
    get() {
        if (_Voicemail20 != null) {
            return _Voicemail20!!
        }
        _Voicemail20 = ImageVector.Builder(
            name = "Voicemail20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveTo(2f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
                moveToRelative(7f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -0.27f, -1f)
                horizontalLineToRelative(2.54f)
                arcTo(2f, 2f, 0f, true, false, 13f, 8f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, 2f, 2f)
                close()
            }
        }.build()
        return _Voicemail20!!
    }

@Suppress("ObjectPropertyName")
private var _Voicemail20: ImageVector? = null
