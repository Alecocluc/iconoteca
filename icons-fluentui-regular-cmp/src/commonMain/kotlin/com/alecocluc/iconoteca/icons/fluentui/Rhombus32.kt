package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rhombus32: ImageVector
    get() {
        if (_Rhombus32 != null) {
            return _Rhombus32!!
        }
        _Rhombus32 = ImageVector.Builder(
            name = "Rhombus32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7.04f)
                arcTo(3.25f, 3.25f, 0f, false, true, 10.53f, 5f)
                horizontalLineToRelative(17.16f)
                curveToRelative(2.3f, 0f, 3.87f, 2.32f, 3.01f, 4.46f)
                lineToRelative(-6.2f, 15.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 21.48f, 27f)
                horizontalLineTo(4.32f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.01f, -4.46f)
                lineToRelative(6.2f, -15.5f)
                close()
                moveTo(10.53f, 7f)
                curveToRelative(-0.5f, 0f, -0.97f, 0.31f, -1.16f, 0.79f)
                lineToRelative(-6.2f, 15.5f)
                curveToRelative(-0.33f, 0.82f, 0.28f, 1.71f, 1.16f, 1.71f)
                horizontalLineToRelative(17.16f)
                curveToRelative(0.5f, 0f, 0.97f, -0.31f, 1.16f, -0.79f)
                lineToRelative(6.2f, -15.5f)
                arcTo(1.25f, 1.25f, 0f, false, false, 27.68f, 7f)
                horizontalLineTo(10.52f)
                close()
            }
        }.build()
        return _Rhombus32!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus32: ImageVector? = null
