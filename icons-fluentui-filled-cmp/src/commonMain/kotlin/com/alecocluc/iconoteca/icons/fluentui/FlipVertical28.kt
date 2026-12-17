package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipVertical28: ImageVector
    get() {
        if (_FlipVertical28 != null) {
            return _FlipVertical28!!
        }
        _FlipVertical28 = ImageVector.Builder(
            name = "FlipVertical28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.54f, 2.16f)
                arcTo(1f, 1f, 0f, false, true, 24f, 3f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.41f, -1.91f)
                lineToRelative(20f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, 0.95f, 0.07f)
                close()
                moveTo(7.66f, 11f)
                horizontalLineTo(22f)
                verticalLineTo(4.55f)
                lineTo(7.66f, 11f)
                close()
                moveTo(24f, 25.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 0.68f)
                lineToRelative(-20.5f, -9.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2.75f, 15f)
                horizontalLineToRelative(20.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _FlipVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical28: ImageVector? = null
