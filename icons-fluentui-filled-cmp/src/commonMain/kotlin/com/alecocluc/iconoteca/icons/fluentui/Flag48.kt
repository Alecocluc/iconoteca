package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flag48: ImageVector
    get() {
        if (_Flag48 != null) {
            return _Flag48!!
        }
        _Flag48 = ImageVector.Builder(
            name = "Flag48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 6f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(35.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(33f)
                horizontalLineToRelative(31.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1f, -1.99f)
                lineTo(33.8f, 19.5f)
                lineToRelative(8.46f, -11.51f)
                arcTo(1.25f, 1.25f, 0f, false, false, 41.25f, 6f)
                horizontalLineTo(8.75f)
                close()
            }
        }.build()
        return _Flag48!!
    }

@Suppress("ObjectPropertyName")
private var _Flag48: ImageVector? = null
