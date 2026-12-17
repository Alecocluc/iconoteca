package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkmark28: ImageVector
    get() {
        if (_Checkmark28 != null) {
            return _Checkmark28!!
        }
        _Checkmark28 = ImageVector.Builder(
            name = "Checkmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.03f, 13.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(7f, 7f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(14f, -14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(10.5f, 19.94f)
                lineToRelative(-6.47f, -6.47f)
                close()
            }
        }.build()
        return _Checkmark28!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark28: ImageVector? = null
