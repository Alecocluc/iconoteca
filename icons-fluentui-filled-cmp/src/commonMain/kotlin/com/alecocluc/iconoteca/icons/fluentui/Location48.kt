package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Location48: ImageVector
    get() {
        if (_Location48 != null) {
            return _Location48!!
        }
        _Location48 = ImageVector.Builder(
            name = "Location48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(17f, 17f, 0f, false, true, 12.98f, 27.98f)
                lineToRelative(-0.02f, 0.02f)
                horizontalLineTo(37f)
                lineTo(26.91f, 42.7f)
                arcToRelative(4f, 4f, 0f, false, true, -5.82f, 0f)
                lineTo(11f, 32f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(-0.02f, -0.02f)
                arcTo(17.04f, 17.04f, 0f, false, true, 7f, 21f)
                arcTo(17f, 17f, 0f, false, true, 24f, 4f)
                close()
                moveToRelative(0f, 11f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _Location48!!
    }

@Suppress("ObjectPropertyName")
private var _Location48: ImageVector? = null
