package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextUnderline20: ImageVector
    get() {
        if (_TextUnderline20 != null) {
            return _TextUnderline20!!
        }
        _TextUnderline20 = ImageVector.Builder(
            name = "TextUnderline20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(9f)
                curveToRelative(0f, 1.37f, 0.34f, 2.74f, 1.16f, 3.78f)
                arcTo(4.67f, 4.67f, 0f, false, false, 10f, 14.5f)
                curveToRelative(1.7f, 0f, 3f, -0.65f, 3.84f, -1.72f)
                arcTo(6.09f, 6.09f, 0f, false, false, 15f, 9f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(9f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -0.84f, 2.85f)
                curveTo(12.13f, 12.53f, 11.3f, 13f, 10f, 13f)
                curveToRelative(-1.3f, 0f, -2.13f, -0.47f, -2.66f, -1.15f)
                arcTo(4.6f, 4.6f, 0f, false, true, 6.5f, 9f)
                verticalLineTo(3.75f)
                close()
                moveTo(5.75f, 15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _TextUnderline20!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderline20: ImageVector? = null
