package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProhibitedMultiple24: ImageVector
    get() {
        if (_ProhibitedMultiple24 != null) {
            return _ProhibitedMultiple24!!
        }
        _ProhibitedMultiple24 = ImageVector.Builder(
            name = "ProhibitedMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.05f, 6.05f)
                arcToRelative(7f, 7f, 0f, false, true, 9.14f, -0.66f)
                lineToRelative(-9.8f, 9.8f)
                arcToRelative(7f, 7f, 0f, false, true, 0.66f, -9.14f)
                close()
                moveToRelative(0.76f, 10.56f)
                lineToRelative(9.8f, -9.8f)
                arcToRelative(7f, 7f, 0f, false, true, -9.8f, 9.8f)
                close()
                moveTo(17.36f, 4.64f)
                arcTo(9f, 9f, 0f, true, false, 4.64f, 17.36f)
                arcTo(9f, 9f, 0f, false, false, 17.36f, 4.64f)
                close()
                moveTo(21f, 11f)
                arcToRelative(10f, 10f, 0f, false, true, -12.83f, 9.6f)
                arcTo(9f, 9f, 0f, false, false, 20.6f, 8.16f)
                curveToRelative(0.26f, 0.9f, 0.4f, 1.85f, 0.4f, 2.83f)
                close()
            }
        }.build()
        return _ProhibitedMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple24: ImageVector? = null
