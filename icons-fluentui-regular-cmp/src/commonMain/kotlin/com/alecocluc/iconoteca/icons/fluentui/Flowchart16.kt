package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flowchart16: ImageVector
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
                moveTo(2f, 3.5f)
                curveTo(2f, 2.67f, 2.67f, 2f, 3.5f, 2f)
                horizontalLineToRelative(2f)
                curveTo(6.33f, 2f, 7f, 2.67f, 7f, 3.5f)
                verticalLineToRelative(2f)
                curveTo(7f, 6.33f, 6.33f, 7f, 5.5f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.88f)
                arcToRelative(1f, 1f, 0f, false, true, 0.2f, 0.16f)
                lineToRelative(1.76f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0.16f, 0.21f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 12.5f)
                verticalLineTo(12f)
                horizontalLineTo(7.12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.16f, 0.2f)
                lineTo(5.2f, 13.97f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineTo(2.04f, 12.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineTo(3.8f, 9.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 8.88f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 5.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(7f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-7.75f, 1.5f)
                lineToRelative(1.75f, 1.75f)
                lineToRelative(1.75f, -1.75f)
                lineTo(4.5f, 9.75f)
                lineTo(2.75f, 11.5f)
                close()
            }
        }.build()
        return _Flowchart16!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart16: ImageVector? = null
