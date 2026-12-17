package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Temperature20: ImageVector
    get() {
        if (_Temperature20 != null) {
            return _Temperature20!!
        }
        _Temperature20 = ImageVector.Builder(
            name = "Temperature20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.9f)
                arcToRelative(2f, 2f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-4.9f)
                close()
                moveTo(6.5f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                verticalLineToRelative(5.67f)
                arcTo(4.48f, 4.48f, 0f, false, true, 10f, 18.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.5f, -7.33f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineToRelative(6.24f)
                lineToRelative(-0.2f, 0.22f)
                arcToRelative(3f, 3f, 0f, true, false, 4.4f, 0f)
                lineToRelative(-0.2f, -0.22f)
                verticalLineTo(5.5f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _Temperature20!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature20: ImageVector? = null
