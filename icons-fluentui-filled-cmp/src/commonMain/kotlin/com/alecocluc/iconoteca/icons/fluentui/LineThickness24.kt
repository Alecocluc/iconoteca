package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineThickness24: ImageVector
    get() {
        if (_LineThickness24 != null) {
            return _LineThickness24!!
        }
        _LineThickness24 = ImageVector.Builder(
            name = "LineThickness24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(-1f, 7.5f)
                curveTo(2f, 9.67f, 2.67f, 9f, 3.5f, 9f)
                horizontalLineToRelative(17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-17f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                close()
                moveTo(2f, 18f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
            }
        }.build()
        return _LineThickness24!!
    }

@Suppress("ObjectPropertyName")
private var _LineThickness24: ImageVector? = null
