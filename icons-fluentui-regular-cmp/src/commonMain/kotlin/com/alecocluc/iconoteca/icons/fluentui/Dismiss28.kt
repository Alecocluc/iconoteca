package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dismiss28: ImageVector
    get() {
        if (_Dismiss28 != null) {
            return _Dismiss28!!
        }
        _Dismiss28 = ImageVector.Builder(
            name = "Dismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.47f, 4.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(15.06f, 14f)
                lineToRelative(8.47f, 8.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(14f, 15.06f)
                lineToRelative(-8.47f, 8.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(12.94f, 14f)
                lineTo(4.47f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(14f, 12.94f)
                lineToRelative(8.47f, -8.47f)
                close()
            }
        }.build()
        return _Dismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss28: ImageVector? = null
