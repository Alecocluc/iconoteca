package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimize16: ImageVector
    get() {
        if (_ArrowMinimize16 != null) {
            return _ArrowMinimize16!!
        }
        _ArrowMinimize16 = ImageVector.Builder(
            name = "ArrowMinimize16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.78f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(10.5f, 4.44f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(6.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.8f, 0.8f)
                horizontalLineTo(12.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.19f)
                lineToRelative(2.22f, -2.22f)
                close()
                moveTo(6.25f, 13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.19f)
                lineToRelative(-2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.22f, -2.22f)
                horizontalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(6.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.8f, 0.8f)
                verticalLineTo(12.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowMinimize16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimize16: ImageVector? = null
