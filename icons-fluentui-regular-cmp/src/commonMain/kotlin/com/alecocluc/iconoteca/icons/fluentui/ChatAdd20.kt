package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatAdd20: ImageVector
    get() {
        if (_ChatAdd20 != null) {
            return _ChatAdd20!!
        }
        _ChatAdd20 = ImageVector.Builder(
            name = "ChatAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(0.35f)
                lineToRelative(0.03f, 0.38f)
                curveToRelative(0.1f, 1.01f, 0.38f, 1.99f, 0.83f, 2.89f)
                lineToRelative(0.06f, 0.12f)
                lineToRelative(-0.9f, 3.64f)
                lineToRelative(-0.02f, 0.08f)
                verticalLineToRelative(0.08f)
                curveToRelative(0.03f, 0.3f, 0.31f, 0.52f, 0.62f, 0.45f)
                lineToRelative(3.65f, -0.91f)
                lineToRelative(0.12f, 0.06f)
                arcTo(8f, 8f, 0f, false, false, 18f, 10f)
                close()
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 3.58f, 6.1f)
                lineToRelative(-0.09f, -0.03f)
                lineToRelative(-0.1f, -0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.18f, 0f)
                lineToRelative(-3.02f, 0.76f)
                lineToRelative(0.75f, -3.02f)
                lineToRelative(0.02f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.07f, -0.27f)
                arcTo(6.97f, 6.97f, 0f, false, true, 3f, 10f)
                close()
            }
        }.build()
        return _ChatAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAdd20: ImageVector? = null
