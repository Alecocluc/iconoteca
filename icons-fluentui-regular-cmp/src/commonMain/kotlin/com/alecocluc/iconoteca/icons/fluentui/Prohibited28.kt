package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Prohibited28: ImageVector
    get() {
        if (_Prohibited28 != null) {
            return _Prohibited28!!
        }
        _Prohibited28 = ImageVector.Builder(
            name = "Prohibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(7.94f, 5.12f)
                lineTo(7.12f, 21.94f)
                arcTo(10.5f, 10.5f, 0f, false, false, 21.93f, 7.13f)
                close()
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -7.94f, 17.38f)
                lineTo(20.88f, 6.06f)
                arcTo(10.46f, 10.46f, 0f, false, false, 14f, 3.5f)
                close()
            }
        }.build()
        return _Prohibited28!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited28: ImageVector? = null
