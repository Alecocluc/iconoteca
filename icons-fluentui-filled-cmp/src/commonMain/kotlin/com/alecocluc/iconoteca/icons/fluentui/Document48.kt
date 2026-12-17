package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Document48: ImageVector
    get() {
        if (_Document48 != null) {
            return _Document48!!
        }
        _Document48 = ImageVector.Builder(
            name = "Document48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                horizontalLineTo(12.25f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(8f, 42.1f, 9.9f, 44f, 12.25f, 44f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineTo(20f)
                horizontalLineTo(28.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 24f, 15.75f)
                verticalLineTo(4f)
                close()
                moveToRelative(15.63f, 13.5f)
                curveToRelative(-0.21f, -0.47f, -0.5f, -0.9f, -0.87f, -1.26f)
                lineToRelative(-11f, -11f)
                curveToRelative(-0.37f, -0.36f, -0.8f, -0.66f, -1.26f, -0.87f)
                verticalLineToRelative(11.38f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11.38f)
                close()
            }
        }.build()
        return _Document48!!
    }

@Suppress("ObjectPropertyName")
private var _Document48: ImageVector? = null
