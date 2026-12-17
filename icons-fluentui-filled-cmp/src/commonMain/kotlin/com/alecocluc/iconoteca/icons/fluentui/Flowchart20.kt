package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flowchart20: ImageVector
    get() {
        if (_Flowchart20 != null) {
            return _Flowchart20!!
        }
        _Flowchart20 = ImageVector.Builder(
            name = "Flowchart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(2f)
                curveTo(7.33f, 3f, 8f, 3.67f, 8f, 4.5f)
                verticalLineToRelative(2f)
                curveTo(8f, 7.33f, 7.33f, 8f, 6.5f, 8f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.84f)
                arcToRelative(1f, 1f, 0f, false, true, 0.2f, 0.16f)
                lineTo(8f, 13.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.16f, 0.2f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(15f)
                horizontalLineTo(8.16f)
                arcToRelative(1f, 1f, 0f, false, true, -0.16f, 0.2f)
                lineTo(6.2f, 17f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(3f, 15.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineTo(4.8f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.2f, -0.16f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 6.5f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Flowchart20!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart20: ImageVector? = null
