package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Medal16: ImageVector
    get() {
        if (_Medal16 != null) {
            return _Medal16!!
        }
        _Medal16 = ImageVector.Builder(
            name = "Medal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveTo(4.28f, 1.15f)
                arcToRelative(2.22f, 2.22f, 0f, false, false, 0.1f, 2.31f)
                lineToRelative(3.05f, 4.58f)
                arcTo(4f, 4f, 0f, false, false, 4.8f, 9.6f)
                lineTo(2.42f, 6.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 4.64f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0f, -0.45f, 0.12f, -0.9f, 0.36f, -1.28f)
                lineToRelative(0.63f, -1.06f)
                curveToRelative(0.3f, -0.5f, 0.76f, -0.87f, 1.29f, -1.06f)
                close()
                moveToRelative(7.44f, 0f)
                curveToRelative(0.53f, 0.2f, 1f, 0.56f, 1.3f, 1.06f)
                lineToRelative(0.62f, 1.06f)
                curveToRelative(0.24f, 0.39f, 0.36f, 0.83f, 0.36f, 1.28f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.49f, -0.15f, 0.97f, -0.42f, 1.38f)
                lineTo(11.2f, 9.6f)
                arcToRelative(4f, 4f, 0f, false, false, -2.63f, -1.56f)
                lineToRelative(3.06f, -4.58f)
                arcToRelative(2.23f, 2.23f, 0f, false, false, 0.1f, -2.3f)
                close()
                moveTo(9.77f, 1f)
                arcToRelative(1.23f, 1.23f, 0f, false, true, 1.02f, 1.9f)
                lineTo(10.07f, 4f)
                horizontalLineTo(5.93f)
                lineToRelative(-0.72f, -1.1f)
                arcTo(1.23f, 1.23f, 0f, false, true, 6.23f, 1f)
                horizontalLineToRelative(3.54f)
                close()
            }
        }.build()
        return _Medal16!!
    }

@Suppress("ObjectPropertyName")
private var _Medal16: ImageVector? = null
