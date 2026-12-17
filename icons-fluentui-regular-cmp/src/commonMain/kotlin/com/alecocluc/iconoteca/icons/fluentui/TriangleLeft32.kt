package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TriangleLeft32: ImageVector
    get() {
        if (_TriangleLeft32 != null) {
            return _TriangleLeft32!!
        }
        _TriangleLeft32 = ImageVector.Builder(
            name = "TriangleLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.68f, 18.84f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -5.69f)
                lineToRelative(19.5f, -10.74f)
                arcTo(3.25f, 3.25f, 0f, false, true, 29f, 5.25f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.82f, 2.84f)
                lineTo(4.68f, 18.84f)
                close()
                moveToRelative(0.97f, -3.94f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.2f)
                lineToRelative(19.5f, 10.74f)
                curveToRelative(0.83f, 0.46f, 1.85f, -0.14f, 1.85f, -1.1f)
                verticalLineTo(5.26f)
                curveToRelative(0f, -0.95f, -1.02f, -1.55f, -1.85f, -1.09f)
                lineTo(5.65f, 14.9f)
                close()
            }
        }.build()
        return _TriangleLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleLeft32: ImageVector? = null
