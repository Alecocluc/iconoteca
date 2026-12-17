package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingToolAccent16: ImageVector
    get() {
        if (_InkingToolAccent16 != null) {
            return _InkingToolAccent16!!
        }
        _InkingToolAccent16 = ImageVector.Builder(
            name = "InkingToolAccent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(-4f, 2.5f)
                lineToRelative(0.52f, 0.48f)
                lineToRelative(-2.4f, 4.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.9f, -0.46f)
                lineToRelative(2.18f, -4.3f)
                lineToRelative(0.6f, -0.47f)
                close()
                moveTo(9f, 13f)
                curveToRelative(0f, 0.83f, -0.45f, 1.5f, -1f, 1.5f)
                reflectiveCurveToRelative(-1f, -0.67f, -1f, -1.5f)
                reflectiveCurveToRelative(0.45f, -1.5f, 1f, -1.5f)
                reflectiveCurveToRelative(1f, 0.67f, 1f, 1.5f)
                close()
            }
        }.build()
        return _InkingToolAccent16!!
    }

@Suppress("ObjectPropertyName")
private var _InkingToolAccent16: ImageVector? = null
