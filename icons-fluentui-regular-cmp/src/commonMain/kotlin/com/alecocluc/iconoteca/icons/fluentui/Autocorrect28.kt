package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Autocorrect28: ImageVector
    get() {
        if (_Autocorrect28 != null) {
            return _Autocorrect28!!
        }
        _Autocorrect28 = ImageVector.Builder(
            name = "Autocorrect28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.69f, 6.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 4.6f, 0.02f)
                lineTo(20f, 12f)
                horizontalLineToRelative(5.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.3f)
                lineToRelative(0.51f, 0.79f)
                arcTo(5.5f, 5.5f, 0f, true, true, 17f, 12f)
                horizontalLineToRelative(1.2f)
                lineToRelative(-3.16f, -4.92f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.1f, -0.01f)
                lineToRelative(-9.56f, 14.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.26f, -0.83f)
                lineToRelative(9.57f, -14.6f)
                close()
                moveTo(17f, 13.5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Autocorrect28!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect28: ImageVector? = null
