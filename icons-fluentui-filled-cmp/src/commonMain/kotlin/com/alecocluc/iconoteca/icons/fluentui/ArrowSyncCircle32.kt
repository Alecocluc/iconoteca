package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncCircle32: ImageVector
    get() {
        if (_ArrowSyncCircle32 != null) {
            return _ArrowSyncCircle32!!
        }
        _ArrowSyncCircle32 = ImageVector.Builder(
            name = "ArrowSyncCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 30f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, -28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                close()
                moveToRelative(8f, -19f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.58f)
                arcToRelative(5f, 5f, 0f, false, false, -8.3f, -1.33f)
                arcToRelative(1f, 1f, 0f, true, true, -1.5f, -1.34f)
                arcTo(6.98f, 6.98f, 0f, false, true, 22f, 12.4f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
                moveTo(9f, 22f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-1.58f)
                arcToRelative(5f, 5f, 0f, false, false, 8.3f, 1.33f)
                arcToRelative(1f, 1f, 0f, true, true, 1.5f, 1.34f)
                arcTo(6.99f, 6.99f, 0f, false, true, 10f, 19.6f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
        }.build()
        return _ArrowSyncCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle32: ImageVector? = null
