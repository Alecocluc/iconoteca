package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatVideo24: ImageVector
    get() {
        if (_ChatVideo24 != null) {
            return _ChatVideo24!!
        }
        _ChatVideo24 = ImageVector.Builder(
            name = "ChatVideo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -18.86f, 4.65f)
                lineToRelative(-1.11f, 4.29f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, 1.04f, 1.04f)
                lineToRelative(4.29f, -1.12f)
                arcTo(10f, 10f, 0f, false, false, 22f, 12f)
                close()
                moveTo(12f, 8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(3f, 5.16f)
                verticalLineToRelative(-2.32f)
                lineToRelative(1.73f, -1.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.27f, 0.54f)
                verticalLineToRelative(4.52f)
                curveToRelative(0f, 0.66f, -0.79f, 1f, -1.27f, 0.54f)
                lineTo(15f, 13.16f)
                close()
            }
        }.build()
        return _ChatVideo24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatVideo24: ImageVector? = null
