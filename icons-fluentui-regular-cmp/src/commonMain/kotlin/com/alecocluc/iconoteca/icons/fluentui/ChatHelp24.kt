package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatHelp24: ImageVector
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
                arcToRelative(10f, 10f, 0f, true, true, -4.59f, 18.89f)
                lineTo(3.6f, 21.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.54f, -1.54f)
                lineToRelative(1.06f, -3.83f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -7.43f, 12.64f)
                lineToRelative(0.15f, 0.27f)
                lineToRelative(-1.1f, 3.98f)
                lineToRelative(3.98f, -1.11f)
                lineToRelative(0.27f, 0.15f)
                arcTo(8.5f, 8.5f, 0f, true, false, 12f, 3.5f)
                close()
                moveToRelative(0f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0f, -8.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                curveToRelative(0f, 1.01f, -0.3f, 1.57f, -1.05f, 2.36f)
                lineToRelative(-0.17f, 0.17f)
                curveToRelative(-0.62f, 0.62f, -0.78f, 0.89f, -0.78f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveToRelative(0f, -1.01f, 0.3f, -1.57f, 1.05f, -2.36f)
                lineToRelative(0.17f, -0.17f)
                curveToRelative(0.62f, -0.62f, 0.78f, -0.89f, 0.78f, -1.47f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, -0.13f)
                verticalLineToRelative(0.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12f, 6.75f)
                close()
            }
        }.build()
        return _ChatHelp24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHelp24: ImageVector? = null
