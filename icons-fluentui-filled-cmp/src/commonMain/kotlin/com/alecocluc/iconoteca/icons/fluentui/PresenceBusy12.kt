package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PresenceBusy12: ImageVector
    get() {
        if (_PresenceBusy12 != null) {
            return _PresenceBusy12!!
        }
        _PresenceBusy12 = ImageVector.Builder(
            name = "PresenceBusy12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                arcTo(6f, 6f, 0f, true, true, 0f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _PresenceBusy12!!
    }

@Suppress("ObjectPropertyName")
private var _PresenceBusy12: ImageVector? = null
