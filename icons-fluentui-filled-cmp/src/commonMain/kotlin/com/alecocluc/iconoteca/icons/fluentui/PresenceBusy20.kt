package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceBusy20: ImageVector
    get() {
        if (_PresenceBusy20 != null) {
            return _PresenceBusy20!!
        }
        _PresenceBusy20 = ImageVector.Builder(
            name = "PresenceBusy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
            }
        }.build()
        return _PresenceBusy20!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBusy20: ImageVector? = null
