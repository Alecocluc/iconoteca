package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleLeft12: ImageVector
    get() {
        if (_TriangleLeft12 != null) {
            return _TriangleLeft12!!
        }
        _TriangleLeft12 = ImageVector.Builder(
            name = "TriangleLeft12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.46f, 6.79f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0f, -1.58f)
                lineToRelative(7.17f, -4.09f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, 1.37f, 0.79f)
                verticalLineToRelative(8.18f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -1.37f, 0.79f)
                lineToRelative(-7.17f, -4.1f)
                close()
                moveTo(2.12f, 6f)
                lineToRelative(6.86f, 3.92f)
                verticalLineTo(2.08f)
                lineTo(2.12f, 6f)
                close()
            }
        }.build()
        return _TriangleLeft12!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleLeft12: ImageVector? = null
