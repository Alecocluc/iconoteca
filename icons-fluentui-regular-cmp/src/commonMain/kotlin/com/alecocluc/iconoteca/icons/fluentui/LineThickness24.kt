package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineThickness24: ImageVector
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
                moveTo(2.75f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(2f, 10.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 12f, 2f, 11.44f, 2f, 10.75f)
                close()
                moveToRelative(0f, 7.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.22f, 2f, 18.25f)
                close()
            }
        }.build()
        return _LineThickness24!!
    }

@Suppress("ObjectPropertyName")
private var _LineThickness24: ImageVector? = null
