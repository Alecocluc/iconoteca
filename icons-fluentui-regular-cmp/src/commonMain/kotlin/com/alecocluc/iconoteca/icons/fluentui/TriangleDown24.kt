package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleDown24: ImageVector
    get() {
        if (_TriangleDown24 != null) {
            return _TriangleDown24!!
        }
        _TriangleDown24 = ImageVector.Builder(
            name = "TriangleDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.3f, 6.37f)
                arcTo(2.25f, 2.25f, 0f, false, true, 4.25f, 3f)
                horizontalLineToRelative(15.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.94f, 3.37f)
                lineToRelative(-7.74f, 13.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.9f, 0f)
                lineTo(2.3f, 6.37f)
                close()
                moveTo(4.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 1.12f)
                lineToRelative(7.75f, 13.5f)
                curveToRelative(0.29f, 0.5f, 1.01f, 0.5f, 1.3f, 0f)
                lineToRelative(7.74f, -13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, -1.12f)
                horizontalLineTo(4.25f)
                close()
            }
        }.build()
        return _TriangleDown24!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown24: ImageVector? = null
