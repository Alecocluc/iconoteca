package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextUnderline24: ImageVector
    get() {
        if (_TextUnderline24 != null) {
            return _TextUnderline24!!
        }
        _TextUnderline24 = ImageVector.Builder(
            name = "TextUnderline24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 19f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(10.6f)
                horizontalLineToRelative(-10.5f)
                close()
                moveToRelative(10.5f, -15f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 4.4f, -2.06f, 6.75f, -6f, 6.75f)
                curveToRelative(-3.86f, 0f, -5.91f, -2.26f, -6f, -6.47f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(6.1f)
                curveTo(7.5f, 14.35f, 8.93f, 16f, 12f, 16f)
                curveToRelative(2.98f, 0f, 4.43f, -1.56f, 4.5f, -4.98f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextUnderline24!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderline24: ImageVector? = null
