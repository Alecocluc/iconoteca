package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crown16: ImageVector
    get() {
        if (_Crown16 != null) {
            return _Crown16!!
        }
        _Crown16 = ImageVector.Builder(
            name = "Crown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(2.4f, -4.28f)
                lineTo(8.76f, 3.65f)
                arcToRelative(1f, 1f, 0f, true, false, -1.52f, 0f)
                lineTo(5.6f, 5.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.14f)
                lineTo(2.48f, 4.68f)
                arcToRelative(1f, 1f, 0f, true, false, -0.9f, 0.82f)
                lineToRelative(1.3f, 6.5f)
                curveToRelative(0.13f, 0.58f, 0.64f, 1f, 1.23f, 1f)
                horizontalLineToRelative(7.78f)
                curveToRelative(0.6f, 0f, 1.1f, -0.42f, 1.22f, -1f)
                lineToRelative(1.3f, -6.5f)
                horizontalLineToRelative(0.09f)
                arcToRelative(1f, 1f, 0f, true, false, -0.98f, -0.82f)
                lineTo(11f, 5.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.14f)
                close()
                moveTo(8f, 4.3f)
                lineToRelative(1.62f, 2.04f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.81f, 0.42f)
                lineToRelative(1.88f, -0.88f)
                lineToRelative(-1.18f, 5.92f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.24f, 0.2f)
                horizontalLineTo(4.1f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.24f, -0.2f)
                lineTo(2.69f, 5.88f)
                lineToRelative(1.88f, 0.88f)
                curveToRelative(0.63f, 0.3f, 1.38f, 0.13f, 1.81f, -0.42f)
                lineTo(8f, 4.3f)
                close()
            }
        }.build()
        return _Crown16!!
    }

@Suppress("ObjectPropertyName")
private var _Crown16: ImageVector? = null
