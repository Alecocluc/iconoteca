package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark24: ImageVector
    get() {
        if (_Checkmark24 != null) {
            return _Checkmark24!!
        }
        _Checkmark24 = ImageVector.Builder(
            name = "Checkmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.5f, 16.59f)
                lineToRelative(-3.8f, -3.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(11f, -11f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineTo(8.5f, 16.6f)
                close()
            }
        }.build()
        return _Checkmark24!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark24: ImageVector? = null
