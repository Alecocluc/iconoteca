package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video28: ImageVector
    get() {
        if (_Video28 != null) {
            return _Video28!!
        }
        _Video28 = ImageVector.Builder(
            name = "Video28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 6f)
                horizontalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18f, 9.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14.25f, 22f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 18.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(21.25f, 10.93f)
                lineTo(19f, 17.75f)
                verticalLineToRelative(-7.5f)
                lineToRelative(4.25f, -2.94f)
                curveToRelative(1.16f, -0.8f, 2.75f, 0.03f, 2.75f, 1.44f)
                verticalLineToRelative(10.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
                close()
            }
        }.build()
        return _Video28!!
    }

@Suppress("ObjectPropertyName")
private var _Video28: ImageVector? = null
