package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceBusy10: ImageVector
    get() {
        if (_PresenceBusy10 != null) {
            return _PresenceBusy10!!
        }
        _PresenceBusy10 = ImageVector.Builder(
            name = "PresenceBusy10",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                arcTo(5f, 5f, 0f, true, true, 0f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
            }
        }.build()
        return _PresenceBusy10!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBusy10: ImageVector? = null
