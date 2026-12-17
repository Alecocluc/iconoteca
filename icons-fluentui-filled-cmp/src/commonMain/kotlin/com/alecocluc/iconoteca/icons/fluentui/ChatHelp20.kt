package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatHelp20: ImageVector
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
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 4.26f, 7.07f)
                lineTo(2.62f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.61f)
                lineToRelative(0.9f, -3.64f)
                arcTo(7.97f, 7.97f, 0f, false, true, 2f, 10f)
                close()
                moveToRelative(7.25f, -2.7f)
                curveToRelative(0.15f, -0.17f, 0.39f, -0.3f, 0.75f, -0.3f)
                reflectiveCurveToRelative(0.6f, 0.13f, 0.75f, 0.3f)
                curveToRelative(0.16f, 0.2f, 0.25f, 0.44f, 0.25f, 0.7f)
                curveToRelative(0f, 0.32f, -0.07f, 0.52f, -0.17f, 0.69f)
                curveToRelative(-0.1f, 0.17f, -0.23f, 0.3f, -0.42f, 0.5f)
                lineToRelative(-0.02f, 0.03f)
                curveToRelative(-0.19f, 0.2f, -0.42f, 0.44f, -0.6f, 0.78f)
                curveToRelative(-0.18f, 0.35f, -0.29f, 0.76f, -0.29f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                curveToRelative(0f, -0.4f, 0.08f, -0.64f, 0.18f, -0.84f)
                curveToRelative(0.1f, -0.2f, 0.24f, -0.35f, 0.43f, -0.55f)
                lineToRelative(0.04f, -0.04f)
                curveToRelative(0.17f, -0.18f, 0.38f, -0.4f, 0.55f, -0.68f)
                curveToRelative(0.18f, -0.32f, 0.3f, -0.7f, 0.3f, -1.19f)
                arcToRelative(1.95f, 1.95f, 0f, false, false, -2f, -2f)
                arcToRelative(1.95f, 1.95f, 0f, false, false, -2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.26f, 0.09f, -0.5f, 0.25f, -0.7f)
                close()
                moveToRelative(1.45f, 6.21f)
                arcToRelative(0.7f, 0.7f, 0f, true, false, -1.4f, 0f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.4f, 0f)
                close()
            }
        }.build()
        return _ChatHelp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHelp20: ImageVector? = null
