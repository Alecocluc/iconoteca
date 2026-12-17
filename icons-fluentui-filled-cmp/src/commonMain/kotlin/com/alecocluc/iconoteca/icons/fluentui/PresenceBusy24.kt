package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceBusy24: ImageVector
    get() {
        if (_PresenceBusy24 != null) {
            return _PresenceBusy24!!
        }
        _PresenceBusy24 = ImageVector.Builder(
            name = "PresenceBusy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _PresenceBusy24!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBusy24: ImageVector? = null
