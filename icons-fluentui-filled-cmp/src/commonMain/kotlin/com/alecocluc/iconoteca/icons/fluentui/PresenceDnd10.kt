package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceDnd10: ImageVector
    get() {
        if (_PresenceDnd10 != null) {
            return _PresenceDnd10!!
        }
        _PresenceDnd10 = ImageVector.Builder(
            name = "PresenceDnd10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 10f)
                arcTo(5f, 5f, 0f, true, false, 5f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveTo(3.5f, 4.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _PresenceDnd10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceDnd10: ImageVector? = null
