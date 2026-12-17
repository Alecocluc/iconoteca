package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Play48: ImageVector
    get() {
        if (_Play48 != null) {
            return _Play48!!
        }
        _Play48 = ImageVector.Builder(
            name = "Play48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.75f, 8.41f)
                lineToRelative(24.42f, 12.7f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 5.77f)
                lineToRelative(-24.42f, 12.7f)
                arcTo(3.25f, 3.25f, 0f, false, true, 12f, 36.7f)
                verticalLineTo(11.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.55f, -2.98f)
                lineToRelative(0.2f, 0.1f)
                close()
                moveToRelative(-1.15f, 2.22f)
                lineToRelative(-0.11f, -0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.99f, 0.71f)
                verticalLineTo(36.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, 0.67f)
                lineTo(40f, 24.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineTo(15.6f, 10.63f)
                close()
            }
        }.build()
        return _Play48!!
    }

@Suppress("ObjectPropertyName")
private var _Play48: ImageVector? = null
