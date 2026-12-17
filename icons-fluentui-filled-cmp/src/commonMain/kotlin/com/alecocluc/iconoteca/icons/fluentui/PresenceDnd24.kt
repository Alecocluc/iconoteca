package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceDnd24: ImageVector
    get() {
        if (_PresenceDnd24 != null) {
            return _PresenceDnd24!!
        }
        _PresenceDnd24 = ImageVector.Builder(
            name = "PresenceDnd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(7.5f, 10.5f)
                horizontalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _PresenceDnd24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceDnd24: ImageVector? = null
