package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Hexagon16: ImageVector
    get() {
        if (_Hexagon16 != null) {
            return _Hexagon16!!
        }
        _Hexagon16 = ImageVector.Builder(
            name = "Hexagon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.4f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.25f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.5f)
                lineToRelative(2.6f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, 0.25f)
                horizontalLineToRelative(5.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.25f)
                lineToRelative(2.6f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.5f)
                lineToRelative(-2.6f, -4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10.6f, 3f)
                horizontalLineTo(5.4f)
                close()
                moveToRelative(-1.3f, -0.25f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.4f, 2f)
                horizontalLineToRelative(5.2f)
                curveToRelative(0.54f, 0f, 1.03f, 0.29f, 1.3f, 0.75f)
                lineToRelative(2.6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 1.5f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, 0.75f)
                horizontalLineTo(5.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -0.75f)
                lineToRelative(-2.6f, -4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.5f)
                lineToRelative(2.6f, -4.5f)
                close()
            }
        }.build()
        return _Hexagon16!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon16: ImageVector? = null
