package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatVideo24: ImageVector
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
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -18.89f, 4.6f)
                lineToRelative(-1.06f, 3.82f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.54f, 1.54f)
                lineToRelative(3.82f, -1.07f)
                arcTo(10f, 10f, 0f, false, false, 22f, 12f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 4.37f, 7.43f)
                lineToRelative(-0.27f, -0.15f)
                lineToRelative(-3.99f, 1.11f)
                lineToRelative(1.11f, -3.98f)
                lineToRelative(-0.15f, -0.27f)
                arcTo(8.46f, 8.46f, 0f, false, true, 3.5f, 12f)
                close()
            }
        }.build()
        return _ChatVideo24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatVideo24: ImageVector? = null
