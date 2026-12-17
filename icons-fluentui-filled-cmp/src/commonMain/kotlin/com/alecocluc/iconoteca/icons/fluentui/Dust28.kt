package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dust28: ImageVector
    get() {
        if (_Dust28 != null) {
            return _Dust28!!
        }
        _Dust28 = ImageVector.Builder(
            name = "Dust28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.24f, 7.74f)
                arcTo(6.5f, 6.5f, 0f, true, true, 21.2f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -10.95f, 6.26f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -12.52f)
                close()
                moveTo(8f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(18f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(9f, 24f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _Dust28!!
    }

@Suppress("ObjectPropertyName")
private var _Dust28: ImageVector? = null
