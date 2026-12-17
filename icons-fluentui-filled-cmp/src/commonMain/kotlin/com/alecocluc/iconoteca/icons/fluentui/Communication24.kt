package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Communication24: ImageVector
    get() {
        if (_Communication24 != null) {
            return _Communication24!!
        }
        _Communication24 = ImageVector.Builder(
            name = "Communication24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.65f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.41f)
                arcToRelative(10f, 10f, 0f, true, true, 14.16f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                arcTo(8f, 8f, 0f, false, false, 12f, 5f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 6.83f, 2.83f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 1.41f)
                arcTo(5.98f, 5.98f, 0f, false, false, 12f, 7f)
                arcToRelative(6f, 6f, 0f, false, false, -4.24f, 10.24f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, -1.41f)
                arcTo(3.98f, 3.98f, 0f, false, true, 8f, 13f)
                close()
            }
        }.build()
        return _Communication24!!
    }

@Suppress("ObjectPropertyName")
private var _Communication24: ImageVector? = null
