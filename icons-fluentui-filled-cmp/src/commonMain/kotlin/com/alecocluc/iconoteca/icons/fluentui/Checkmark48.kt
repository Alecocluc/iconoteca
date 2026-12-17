package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark48: ImageVector
    get() {
        if (_Checkmark48 != null) {
            return _Checkmark48!!
        }
        _Checkmark48 = ImageVector.Builder(
            name = "Checkmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.32f, 12.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.02f, 2.12f)
                lineToRelative(-22.25f, 22f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, 0f)
                lineToRelative(-9.25f, -9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.1f, -2.15f)
                lineToRelative(8.2f, 7.98f)
                lineToRelative(21.2f, -20.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0.02f)
                close()
            }
        }.build()
        return _Checkmark48!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark48: ImageVector? = null
