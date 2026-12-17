package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkmark24: ImageVector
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
                moveTo(4.53f, 12.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(11f, -11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(8.5f, 16.94f)
                lineToRelative(-3.97f, -3.97f)
                close()
            }
        }.build()
        return _Checkmark24!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark24: ImageVector? = null
