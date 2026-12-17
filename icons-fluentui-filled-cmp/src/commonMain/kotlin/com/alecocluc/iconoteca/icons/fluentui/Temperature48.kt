package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Temperature48: ImageVector
    get() {
        if (_Temperature48 != null) {
            return _Temperature48!!
        }
        _Temperature48 = ImageVector.Builder(
            name = "Temperature48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 9f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(15.2f)
                lineToRelative(-0.48f, 0.45f)
                arcToRelative(6.25f, 6.25f, 0f, true, false, 8.47f, 0f)
                lineToRelative(-0.49f, -0.44f)
                verticalLineTo(12.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 24f, 9f)
                close()
                moveToRelative(-6.75f, 3.75f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, 13.5f, 0f)
                verticalLineToRelative(13.93f)
                arcToRelative(9.25f, 9.25f, 0f, true, true, -13.5f, 0f)
                verticalLineTo(12.75f)
                close()
                moveTo(28f, 33f)
                arcToRelative(4f, 4f, 0f, true, true, -5.5f, -3.7f)
                verticalLineTo(18.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(10.8f)
                arcTo(4f, 4f, 0f, false, true, 28f, 33f)
                close()
            }
        }.build()
        return _Temperature48!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature48: ImageVector? = null
