package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ApprovalsApp28: ImageVector
    get() {
        if (_ApprovalsApp28 != null) {
            return _ApprovalsApp28!!
        }
        _ApprovalsApp28 = ImageVector.Builder(
            name = "ApprovalsApp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(3.01f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.41f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineToRelative(1.29f, -1.28f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 8.9f, 8.94f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0.1f)
                arcTo(10.5f, 10.5f, 0f, true, true, 13.6f, 5.02f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(5.9f, 10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.4f)
                lineToRelative(1.3f, 1.29f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
            }
        }.build()
        return _ApprovalsApp28!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalsApp28: ImageVector? = null
