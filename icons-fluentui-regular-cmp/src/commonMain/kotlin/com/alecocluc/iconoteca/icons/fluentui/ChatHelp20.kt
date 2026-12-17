package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatHelp20: ImageVector
    get() {
        if (_ChatHelp20 != null) {
            return _ChatHelp20!!
        }
        _ChatHelp20 = ImageVector.Builder(
            name = "ChatHelp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 7.3f)
                curveToRelative(-0.16f, 0.2f, -0.25f, 0.44f, -0.25f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, 2f, -2f)
                arcToRelative(1.95f, 1.95f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 0.49f, -0.12f, 0.87f, -0.3f, 1.19f)
                curveToRelative(-0.17f, 0.28f, -0.38f, 0.5f, -0.55f, 0.68f)
                lineToRelative(-0.04f, 0.04f)
                curveToRelative(-0.19f, 0.2f, -0.33f, 0.35f, -0.43f, 0.55f)
                curveToRelative(-0.1f, 0.2f, -0.18f, 0.45f, -0.18f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(2.71f, 2.71f, 0f, false, true, 0.89f, -2.07f)
                lineToRelative(0.02f, -0.02f)
                curveToRelative(0.19f, -0.2f, 0.32f, -0.34f, 0.42f, -0.51f)
                curveToRelative(0.1f, -0.17f, 0.17f, -0.37f, 0.17f, -0.69f)
                curveToRelative(0f, -0.26f, -0.09f, -0.5f, -0.25f, -0.7f)
                arcTo(0.95f, 0.95f, 0f, false, false, 10f, 7f)
                curveToRelative(-0.36f, 0f, -0.6f, 0.13f, -0.75f, 0.3f)
                close()
                moveToRelative(0.75f, 6.91f)
                arcToRelative(0.7f, 0.7f, 0f, true, false, 0f, -1.4f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, 1.4f)
                close()
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 4.26f, 7.07f)
                lineTo(2.62f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.61f)
                lineToRelative(0.9f, -3.64f)
                arcTo(7.97f, 7.97f, 0f, false, true, 2f, 10f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(7f, 7f, 0f, false, false, -6.1f, 10.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, 0.37f)
                lineToRelative(-0.75f, 3.02f)
                lineToRelative(3.02f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, 0.05f)
                arcTo(7f, 7f, 0f, true, false, 10f, 3f)
                close()
            }
        }.build()
        return _ChatHelp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHelp20: ImageVector? = null
