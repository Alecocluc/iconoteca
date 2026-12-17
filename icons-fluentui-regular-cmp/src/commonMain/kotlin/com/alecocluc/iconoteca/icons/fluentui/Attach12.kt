package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Attach12: ImageVector
    get() {
        if (_Attach12 != null) {
            return _Attach12!!
        }
        _Attach12 = ImageVector.Builder(
            name = "Attach12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.01f, 2.58f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, -2.83f, 0f)
                lineTo(2.85f, 5.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3.33f, -3.28f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, 4.24f, 0.02f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 0f, 4.23f)
                lineToRelative(-4.33f, 4.32f)
                curveToRelative(-0.77f, 0.76f, -2.01f, 0.76f, -2.78f, 0f)
                curveToRelative(-0.76f, -0.76f, -0.76f, -2f, 0f, -2.76f)
                lineToRelative(4.04f, -4.03f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                lineTo(3.32f, 8.38f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0f, 1.35f)
                curveToRelative(0.38f, 0.38f, 0.98f, 0.38f, 1.36f, 0f)
                lineTo(9f, 5.41f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.83f)
                close()
            }
        }.build()
        return _Attach12!!
    }

@Suppress("ObjectPropertyName")
private var _Attach12: ImageVector? = null
