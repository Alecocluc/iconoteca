package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiple12: ImageVector
    get() {
        if (_ChatMultiple12 != null) {
            return _ChatMultiple12!!
        }
        _ChatMultiple12 = ImageVector.Builder(
            name = "ChatMultiple12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.95f, 4.3f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, 0.55f, 4.63f)
                lineToRelative(0.47f, 1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.63f)
                lineToRelative(-1.41f, -0.47f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -4.63f, -0.55f)
                arcToRelative(4.96f, 4.96f, 0f, false, false, 1.83f, -0.08f)
                arcToRelative(3f, 3f, 0f, false, false, 2.47f, -0.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, -0.06f)
                lineToRelative(0.68f, 0.23f)
                lineToRelative(-0.23f, -0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, -0.43f)
                arcToRelative(2.98f, 2.98f, 0f, false, false, 0.33f, -2.47f)
                arcToRelative(5.01f, 5.01f, 0f, false, false, 0.08f, -1.83f)
                close()
                moveTo(5f, 1f)
                arcToRelative(4f, 4f, 0f, true, true, -1.93f, 7.5f)
                lineToRelative(-1.41f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.47f, -1.41f)
                arcTo(4f, 4f, 0f, false, true, 5f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3f, 3f, 0f, false, false, -2.54f, 4.6f)
                curveToRelative(0.08f, 0.13f, 0.1f, 0.29f, 0.06f, 0.43f)
                lineToRelative(-0.23f, 0.68f)
                lineToRelative(0.68f, -0.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.06f)
                arcTo(3f, 3f, 0f, true, false, 5f, 2f)
                close()
            }
        }.build()
        return _ChatMultiple12!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple12: ImageVector? = null
