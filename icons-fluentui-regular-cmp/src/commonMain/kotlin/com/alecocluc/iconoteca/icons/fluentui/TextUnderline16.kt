package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextUnderline16: ImageVector
    get() {
        if (_TextUnderline16 != null) {
            return _TextUnderline16!!
        }
        _TextUnderline16 = ImageVector.Builder(
            name = "TextUnderline16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.62f, 1.38f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.38f, 3f, -3f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 2.18f, -1.82f, 4f, -4f, 4f)
                curveToRelative(-2.18f, 0f, -4f, -1.82f, -4f, -4f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(4f, 13.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextUnderline16!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderline16: ImageVector? = null
