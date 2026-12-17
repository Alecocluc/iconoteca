package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleRight20: ImageVector
    get() {
        if (_TriangleRight20 != null) {
            return _TriangleRight20!!
        }
        _TriangleRight20 = ImageVector.Builder(
            name = "TriangleRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.21f, 11.32f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.64f)
                lineToRelative(-12f, -6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.2f, 1.32f)
                verticalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.2f, 1.32f)
                lineToRelative(12f, -6.5f)
                close()
                moveToRelative(-0.47f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.88f)
                lineToRelative(-12f, 6.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.38f, 0.4f, -0.62f, 0.74f, -0.44f)
                lineToRelative(12f, 6.5f)
                close()
            }
        }.build()
        return _TriangleRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight20: ImageVector? = null
