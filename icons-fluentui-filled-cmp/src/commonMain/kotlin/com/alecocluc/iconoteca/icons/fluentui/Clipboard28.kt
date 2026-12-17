package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clipboard28: ImageVector
    get() {
        if (_Clipboard28 != null) {
            return _Clipboard28!!
        }
        _Clipboard28 = ImageVector.Builder(
            name = "Clipboard28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.45f, 4f)
                horizontalLineToRelative(1.8f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 6.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(1.8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.2f, 0f, 2.22f, 0.86f, 2.45f, 2f)
                close()
                moveTo(11f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _Clipboard28!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard28: ImageVector? = null
