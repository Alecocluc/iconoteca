package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleRight16: ImageVector
    get() {
        if (_TriangleRight16 != null) {
            return _TriangleRight16!!
        }
        _TriangleRight16 = ImageVector.Builder(
            name = "TriangleRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.22f, 6.69f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.63f)
                lineToRelative(-10f, 5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.22f, 1.2f)
                lineToRelative(10f, 5.5f)
                close()
                moveToRelative(-0.48f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.88f)
                lineToRelative(-10f, -5.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 2.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.38f, 0.4f, 0.62f, 0.74f, 0.44f)
                lineToRelative(10f, -5.5f)
                close()
            }
        }.build()
        return _TriangleRight16!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight16: ImageVector? = null
