package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Chat12: ImageVector
    get() {
        if (_Chat12 != null) {
            return _Chat12!!
        }
        _Chat12 = ImageVector.Builder(
            name = "Chat12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 2.6f, 4.38f)
                lineToRelative(-1.95f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.6f, -1.95f)
                arcTo(4.98f, 4.98f, 0f, false, true, 1f, 6f)
                close()
                moveToRelative(5f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -3.42f, 6.08f)
                curveToRelative(0.08f, 0.12f, 0.1f, 0.27f, 0.05f, 0.4f)
                lineToRelative(-0.38f, 1.26f)
                lineToRelative(1.26f, -0.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.05f)
                arcTo(4f, 4f, 0f, true, false, 6f, 2f)
                close()
            }
        }.build()
        return _Chat12!!
    }

@Suppress("ObjectPropertyName")
private var _Chat12: ImageVector? = null
