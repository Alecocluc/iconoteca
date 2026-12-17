package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rhombus16: ImageVector
    get() {
        if (_Rhombus16 != null) {
            return _Rhombus16!!
        }
        _Rhombus16 = ImageVector.Builder(
            name = "Rhombus16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.9f, 4.07f)
                curveTo(4.16f, 3.42f, 4.8f, 3f, 5.5f, 3f)
                horizontalLineToRelative(7.75f)
                curveToRelative(1.25f, 0f, 2.1f, 1.28f, 1.61f, 2.43f)
                lineToRelative(-2.74f, 6.5f)
                curveToRelative(-0.28f, 0.65f, -0.91f, 1.07f, -1.62f, 1.07f)
                horizontalLineTo(2.76f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.62f, -2.43f)
                lineToRelative(2.75f, -6.5f)
                close()
                moveTo(5.5f, 4f)
                curveToRelative(-0.3f, 0f, -0.57f, 0.18f, -0.69f, 0.46f)
                lineToRelative(-2.75f, 6.5f)
                curveToRelative(-0.2f, 0.5f, 0.16f, 1.04f, 0.7f, 1.04f)
                horizontalLineToRelative(7.74f)
                curveToRelative(0.3f, 0f, 0.58f, -0.18f, 0.7f, -0.46f)
                lineToRelative(2.74f, -6.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 13.25f, 4f)
                horizontalLineTo(5.5f)
                close()
            }
        }.build()
        return _Rhombus16!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus16: ImageVector? = null
