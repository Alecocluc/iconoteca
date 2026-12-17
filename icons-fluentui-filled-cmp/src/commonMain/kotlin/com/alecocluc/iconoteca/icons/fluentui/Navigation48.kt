package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Navigation48: ImageVector
    get() {
        if (_Navigation48 != null) {
            return _Navigation48!!
        }
        _Navigation48 = ImageVector.Builder(
            name = "Navigation48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-37f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 11.5f)
                close()
                moveToRelative(0f, 13f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-37f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 24.5f)
                close()
                moveTo(5.5f, 36f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(37f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-37f)
                close()
            }
        }.build()
        return _Navigation48!!
    }

@Suppress("ObjectPropertyName")
private var _Navigation48: ImageVector? = null
