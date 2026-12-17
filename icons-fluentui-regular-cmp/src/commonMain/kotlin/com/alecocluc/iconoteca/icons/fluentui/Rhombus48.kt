package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rhombus48: ImageVector
    get() {
        if (_Rhombus48 != null) {
            return _Rhombus48!!
        }
        _Rhombus48 = ImageVector.Builder(
            name = "Rhombus48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11.04f)
                arcTo(4.75f, 4.75f, 0f, false, true, 16.45f, 8f)
                horizontalLineToRelative(23.8f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 4.44f, 6.46f)
                lineToRelative(-8.69f, 22.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 31.56f, 40f)
                horizontalLineTo(7.76f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.44f, -6.46f)
                lineToRelative(8.69f, -22.5f)
                close()
                moveToRelative(4.44f, -0.54f)
                curveToRelative(-0.93f, 0f, -1.77f, 0.57f, -2.1f, 1.44f)
                lineToRelative(-8.68f, 22.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, 3.06f)
                horizontalLineToRelative(23.8f)
                curveToRelative(0.93f, 0f, 1.77f, -0.57f, 2.1f, -1.44f)
                lineToRelative(8.69f, -22.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.1f, -3.06f)
                horizontalLineTo(16.44f)
                close()
            }
        }.build()
        return _Rhombus48!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus48: ImageVector? = null
