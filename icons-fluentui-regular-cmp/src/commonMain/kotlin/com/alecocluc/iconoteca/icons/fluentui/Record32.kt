package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Record32: ImageVector
    get() {
        if (_Record32 != null) {
            return _Record32!!
        }
        _Record32 = ImageVector.Builder(
            name = "Record32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 25f)
                arcToRelative(9f, 9f, 0f, true, false, 0f, -18f)
                arcToRelative(9f, 9f, 0f, false, false, 0f, 18f)
                close()
                moveToRelative(0f, -23f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _Record32!!
    }

@Suppress("ObjectPropertyName")
private var _Record32: ImageVector? = null
