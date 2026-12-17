package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flowchart16: ImageVector
    get() {
        if (_Flowchart16 != null) {
            return _Flowchart16!!
        }
        _Flowchart16 = ImageVector.Builder(
            name = "Flowchart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(2f)
                curveTo(2f, 6.33f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.88f)
                arcToRelative(1f, 1f, 0f, false, false, -0.2f, 0.16f)
                lineTo(2.03f, 10.8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(1.75f, -1.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0.16f, -0.21f)
                horizontalLineTo(9f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveTo(9.67f, 9f, 9f, 9.67f, 9f, 10.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(7.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.16f, -0.2f)
                lineTo(5.2f, 9.03f)
                arcTo(1f, 1f, 0f, false, false, 5f, 8.88f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.5f)
                curveTo(6.33f, 7f, 7f, 6.33f, 7f, 5.5f)
                verticalLineToRelative(-2f)
                curveTo(7f, 2.67f, 6.33f, 2f, 5.5f, 2f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Flowchart16!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart16: ImageVector? = null
