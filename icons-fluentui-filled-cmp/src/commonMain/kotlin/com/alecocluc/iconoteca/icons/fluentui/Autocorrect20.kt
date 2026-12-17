package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autocorrect20: ImageVector
    get() {
        if (_Autocorrect20 != null) {
            return _Autocorrect20!!
        }
        _Autocorrect20 = ImageVector.Builder(
            name = "Autocorrect20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.17f, 14.75f)
                lineTo(8.03f, 4.16f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.94f, 0f)
                lineTo(14.1f, 8f)
                horizontalLineToRelative(3.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.26f)
                arcToRelative(4.25f, 4.25f, 0f, true, true, -2.89f, -1.49f)
                lineToRelative(0.15f, -0.01f)
                horizontalLineToRelative(0.03f)
                lineToRelative(-1.84f, -3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.87f, 0f)
                lineTo(3.47f, 15.5f)
                lineToRelative(-0.06f, 0.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.31f, -0.73f)
                lineToRelative(0.07f, -0.13f)
                close()
                moveTo(9f, 12.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -5.5f, 0f)
                close()
            }
        }.build()
        return _Autocorrect20!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect20: ImageVector? = null
