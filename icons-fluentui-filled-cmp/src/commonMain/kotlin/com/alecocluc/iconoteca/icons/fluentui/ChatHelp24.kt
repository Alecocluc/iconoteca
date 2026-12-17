package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatHelp24: ImageVector
    get() {
        if (_ChatHelp24 != null) {
            return _ChatHelp24!!
        }
        _ChatHelp24 = ImageVector.Builder(
            name = "ChatHelp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, -4.64f, 18.86f)
                lineToRelative(-4.3f, 1.12f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -1.03f, -1.04f)
                lineToRelative(1.11f, -4.29f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(0f, 13.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(0f, -8.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.25f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.1f)
                verticalLineToRelative(-0.23f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0.13f)
                curveToRelative(0f, 0.54f, -0.13f, 0.8f, -0.64f, 1.33f)
                lineToRelative(-0.3f, 0.31f)
                curveToRelative(-0.76f, 0.79f, -1.06f, 1.35f, -1.06f, 2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.54f, 0.13f, -0.8f, 0.64f, -1.33f)
                lineToRelative(0.3f, -0.31f)
                curveToRelative(0.76f, -0.79f, 1.06f, -1.35f, 1.06f, -2.36f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12f, 6.75f)
                close()
            }
        }.build()
        return _ChatHelp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHelp24: ImageVector? = null
