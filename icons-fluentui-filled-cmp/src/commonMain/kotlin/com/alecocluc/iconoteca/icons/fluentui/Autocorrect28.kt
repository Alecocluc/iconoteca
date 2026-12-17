package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autocorrect28: ImageVector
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
                moveTo(11.46f, 6.36f)
                arcToRelative(3f, 3f, 0f, false, true, 5.04f, 0.05f)
                lineTo(20.02f, 12f)
                horizontalLineTo(25f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-3.73f)
                lineToRelative(0.14f, 0.2f)
                curveToRelative(0.17f, 0.25f, 0.33f, 0.5f, 0.47f, 0.77f)
                lineToRelative(0.02f, 0.03f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -4.9f, -3f)
                horizontalLineToRelative(0.65f)
                lineToRelative(-2.84f, -4.53f)
                arcToRelative(1f, 1f, 0f, false, false, -1.68f, -0.01f)
                lineToRelative(-9.3f, 14.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.66f, -1.1f)
                lineToRelative(9.29f, -14.1f)
                close()
                moveTo(17f, 14f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _Autocorrect28!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect28: ImageVector? = null
