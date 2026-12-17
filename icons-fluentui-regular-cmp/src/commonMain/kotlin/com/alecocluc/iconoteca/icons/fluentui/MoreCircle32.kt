package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoreCircle32: ImageVector
    get() {
        if (_MoreCircle32 != null) {
            return _MoreCircle32!!
        }
        _MoreCircle32 = ImageVector.Builder(
            name = "MoreCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(8f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                close()
            }
        }.build()
        return _MoreCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _MoreCircle32: ImageVector? = null
