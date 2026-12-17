package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TriangleRight12: ImageVector
    get() {
        if (_TriangleRight12 != null) {
            return _TriangleRight12!!
        }
        _TriangleRight12 = ImageVector.Builder(
            name = "TriangleRight12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.54f, 6.79f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0f, -1.58f)
                lineTo(3.37f, 1.12f)
                arcTo(0.92f, 0.92f, 0f, false, false, 2f, 1.91f)
                verticalLineTo(10.09f)
                curveToRelative(0f, 0.7f, 0.76f, 1.14f, 1.37f, 0.79f)
                lineToRelative(7.17f, -4.1f)
                close()
            }
        }.build()
        return _TriangleRight12!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight12: ImageVector? = null
