package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video48: ImageVector
    get() {
        if (_Video48 != null) {
            return _Video48!!
        }
        _Video48 = ImageVector.Builder(
            name = "Video48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16.25f)
                curveTo(4f, 12.8f, 6.8f, 10f, 10.25f, 10f)
                horizontalLineToRelative(14.5f)
                curveTo(28.2f, 10f, 31f, 12.8f, 31f, 16.25f)
                verticalLineToRelative(15.5f)
                curveTo(31f, 35.2f, 28.2f, 38f, 24.75f, 38f)
                horizontalLineToRelative(-14.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 31.75f)
                verticalLineToRelative(-15.5f)
                close()
                moveToRelative(34.9f, 19.17f)
                lineTo(33f, 31.34f)
                verticalLineTo(16.66f)
                lineToRelative(5.9f, -4.08f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.1f, 2.68f)
                verticalLineToRelative(17.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -5.1f, 2.68f)
                close()
            }
        }.build()
        return _Video48!!
    }

@Suppress("ObjectPropertyName")
private var _Video48: ImageVector? = null
