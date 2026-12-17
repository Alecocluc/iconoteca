package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleDown12: ImageVector
    get() {
        if (_TriangleDown12 != null) {
            return _TriangleDown12!!
        }
        _TriangleDown12 = ImageVector.Builder(
            name = "TriangleDown12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.79f, 10.54f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.58f, 0f)
                lineTo(1.12f, 3.37f)
                arcTo(0.92f, 0.92f, 0f, false, true, 1.91f, 2f)
                horizontalLineToRelative(8.18f)
                curveToRelative(0.7f, 0f, 1.14f, 0.76f, 0.79f, 1.37f)
                lineToRelative(-4.1f, 7.17f)
                close()
                moveTo(6f, 9.88f)
                lineToRelative(3.92f, -6.86f)
                horizontalLineTo(2.08f)
                lineTo(6f, 9.88f)
                close()
            }
        }.build()
        return _TriangleDown12!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleDown12: ImageVector? = null
