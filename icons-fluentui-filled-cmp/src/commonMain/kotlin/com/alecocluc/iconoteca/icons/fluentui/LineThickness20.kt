package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineThickness20: ImageVector
    get() {
        if (_LineThickness20 != null) {
            return _LineThickness20!!
        }
        _LineThickness20 = ImageVector.Builder(
            name = "LineThickness20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(2f, 9.25f)
                curveTo(2f, 8.56f, 2.56f, 8f, 3.25f, 8f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 10.5f, 2f, 9.94f, 2f, 9.25f)
                close()
                moveToRelative(0f, 5.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                horizontalLineTo(3.75f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _LineThickness20!!
    }

@Suppress("ObjectPropertyName")
private var _LineThickness20: ImageVector? = null
