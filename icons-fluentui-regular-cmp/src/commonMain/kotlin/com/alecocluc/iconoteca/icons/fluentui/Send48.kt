package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Send48: ImageVector
    get() {
        if (_Send48 != null) {
            return _Send48!!
        }
        _Send48 = ImageVector.Builder(
            name = "Send48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.13f, 6.96f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.14f, -2.7f)
                lineToRelative(35.49f, 17.73f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.03f)
                lineTo(7.27f, 43.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.14f, -2.7f)
                lineTo(9.69f, 24f)
                lineTo(4.13f, 6.96f)
                close()
                moveToRelative(7.78f, 18.3f)
                lineTo(6.69f, 41.24f)
                lineTo(41.19f, 24f)
                lineTo(6.7f, 6.76f)
                lineToRelative(5.22f, 16f)
                horizontalLineToRelative(16.84f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(11.91f)
                close()
            }
        }.build()
        return _Send48!!
    }

@Suppress("ObjectPropertyName")
private var _Send48: ImageVector? = null
