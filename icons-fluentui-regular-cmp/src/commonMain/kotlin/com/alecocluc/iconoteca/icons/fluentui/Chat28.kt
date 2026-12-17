package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Chat28: ImageVector
    get() {
        if (_Chat28 != null) {
            return _Chat28!!
        }
        _Chat28 = ImageVector.Builder(
            name = "Chat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.07f, 23.27f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, -4.34f, -4.34f)
                curveToRelative(0.18f, 0.35f, 0.22f, 0.75f, 0.12f, 1.12f)
                lineTo(3.6f, 24.39f)
                lineToRelative(4.34f, -1.24f)
                curveToRelative(0.38f, -0.1f, 0.78f, -0.06f, 1.12f, 0.12f)
                close()
                moveTo(14f, 26f)
                curveToRelative(-2.04f, 0f, -3.96f, -0.5f, -5.64f, -1.4f)
                lineTo(3.6f, 25.95f)
                curveToRelative(-0.94f, 0.27f, -1.8f, -0.6f, -1.54f, -1.54f)
                lineToRelative(1.36f, -4.77f)
                arcTo(12f, 12f, 0f, true, true, 14f, 26f)
                close()
                moveTo(9.5f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0f, 4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Chat28!!
    }

@Suppress("ObjectPropertyName")
private var _Chat28: ImageVector? = null
