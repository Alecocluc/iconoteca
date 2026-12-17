package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pentagon48: ImageVector
    get() {
        if (_Pentagon48 != null) {
            return _Pentagon48!!
        }
        _Pentagon48 = ImageVector.Builder(
            name = "Pentagon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 4.31f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 5f, 0f)
                lineToRelative(15.75f, 11.46f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 1.54f, 4.75f)
                lineToRelative(-6.01f, 18.54f)
                arcTo(4.25f, 4.25f, 0f, false, true, 33.73f, 42f)
                horizontalLineTo(14.27f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.04f, -2.94f)
                lineTo(4.2f, 20.52f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 1.54f, -4.75f)
                lineTo(21.5f, 4.3f)
                close()
            }
        }.build()
        return _Pentagon48!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon48: ImageVector? = null
