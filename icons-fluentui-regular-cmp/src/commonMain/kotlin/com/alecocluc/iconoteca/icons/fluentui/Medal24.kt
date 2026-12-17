package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Medal24: ImageVector
    get() {
        if (_Medal24 != null) {
            return _Medal24!!
        }
        _Medal24 = ImageVector.Builder(
            name = "Medal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.05f, 2f)
                curveToRelative(0.99f, 0f, 1.92f, 0.45f, 2.54f, 1.22f)
                lineToRelative(0.7f, 0.88f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0.16f, 3.83f)
                lineToRelative(-4.25f, 6.36f)
                arcToRelative(5f, 5f, 0f, true, true, -8.41f, 0f)
                lineTo(3.55f, 7.93f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0.16f, -3.83f)
                lineToRelative(0.7f, -0.88f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.95f, 2f)
                horizontalLineToRelative(10.1f)
                close()
                moveTo(12f, 13.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(6.01f, 3.77f)
                curveToRelative(-0.16f, 0.1f, -0.3f, 0.24f, -0.42f, 0.39f)
                lineToRelative(-0.7f, 0.87f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.1f, 2.07f)
                lineToRelative(4.03f, 6.04f)
                curveToRelative(0.62f, -0.51f, 1.36f, -0.87f, 2.18f, -1.04f)
                lineToRelative(-4.66f, -7f)
                arcTo(2f, 2f, 0f, false, true, 6f, 3.78f)
                close()
                moveTo(18f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, -0.34f, 1.1f)
                lineToRelative(-4.66f, 7f)
                curveToRelative(0.81f, 0.16f, 1.56f, 0.53f, 2.17f, 1.04f)
                lineToRelative(4.04f, -6.04f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.1f, -2.07f)
                lineToRelative(-0.7f, -0.87f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.43f, -0.39f)
                arcTo(2f, 2f, 0f, false, true, 18f, 4f)
                close()
                moveTo(9.73f, 7.5f)
                lineTo(12f, 10.9f)
                lineToRelative(2.26f, -3.4f)
                horizontalLineTo(9.73f)
                close()
                moveTo(8f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.42f, 0.78f)
                lineTo(8.73f, 6f)
                horizontalLineToRelative(6.53f)
                lineToRelative(1.15f, -1.72f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16f, 3.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Medal24!!
    }

@Suppress("ObjectPropertyName")
private var _Medal24: ImageVector? = null
