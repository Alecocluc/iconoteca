package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatPerson20: ImageVector
    get() {
        if (_ChatPerson20 != null) {
            return _ChatPerson20!!
        }
        _ChatPerson20 = ImageVector.Builder(
            name = "ChatPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, -3.61f, 15.14f)
                lineToRelative(-0.12f, -0.06f)
                lineToRelative(-3.65f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.44f)
                verticalLineToRelative(-0.08f)
                lineToRelative(0.01f, -0.08f)
                lineToRelative(0.91f, -3.64f)
                lineToRelative(-0.06f, -0.12f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(-2.5f, 8f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.12f, 0.46f, 2.01f, 1.21f, 2.62f)
                curveToRelative(0.74f, 0.59f, 1.74f, 0.88f, 2.79f, 0.88f)
                reflectiveCurveToRelative(2.05f, -0.29f, 2.79f, -0.88f)
                curveToRelative(0.75f, -0.6f, 1.21f, -1.5f, 1.21f, -2.62f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(10f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _ChatPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatPerson20: ImageVector? = null
