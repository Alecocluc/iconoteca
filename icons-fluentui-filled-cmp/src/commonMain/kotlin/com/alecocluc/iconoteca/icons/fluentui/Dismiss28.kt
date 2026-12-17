package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dismiss28: ImageVector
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
                moveTo(22.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineTo(15.42f, 14f)
                lineToRelative(8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(14f, 15.42f)
                lineToRelative(-8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(12.58f, 14f)
                lineToRelative(-8.3f, -8.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.4f)
                lineTo(14f, 12.58f)
                lineToRelative(8.3f, -8.3f)
                close()
            }
        }.build()
        return _Dismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss28: ImageVector? = null
