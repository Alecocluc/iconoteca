package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DismissCircle32: ImageVector
    get() {
        if (_DismissCircle32 != null) {
            return _DismissCircle32!!
        }
        _DismissCircle32 = ImageVector.Builder(
            name = "DismissCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(19.7f, -5.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(16f, 14.58f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineTo(14.58f, 16f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineTo(16f, 17.42f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(17.42f, 16f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                close()
            }
        }.build()
        return _DismissCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _DismissCircle32: ImageVector? = null
