package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cloud32: ImageVector
    get() {
        if (_Cloud32 != null) {
            return _Cloud32!!
        }
        _Cloud32 = ImageVector.Builder(
            name = "Cloud32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.4f, 10f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, -1.4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                curveToRelative(-3.62f, 0f, -5f, 2.53f, -5f, 4f)
                curveToRelative(0f, 0.85f, 0.22f, 1.84f, 0.88f, 2.6f)
                curveTo(5.52f, 22.31f, 6.7f, 23f, 9f, 23f)
                horizontalLineToRelative(14f)
                curveToRelative(1.85f, 0f, 3.08f, -0.45f, 3.84f, -1.11f)
                curveToRelative(0.74f, -0.64f, 1.16f, -1.6f, 1.16f, -2.89f)
                curveToRelative(0f, -1.16f, -0.56f, -2.14f, -1.49f, -2.85f)
                arcTo(5.85f, 5.85f, 0f, false, false, 23f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -2.2f, -0.87f, -3.67f, -2f, -4.6f)
                arcTo(6.46f, 6.46f, 0f, false, false, 16f, 8f)
                curveToRelative(-2.2f, 0f, -3.67f, 0.87f, -4.6f, 2f)
                close()
                moveTo(9.85f, 8.75f)
                arcTo(7.64f, 7.64f, 0f, false, true, 16f, 6f)
                curveToRelative(1.7f, 0f, 3.68f, 0.56f, 5.26f, 1.85f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, 2.7f, 5.2f)
                curveToRelative(1.37f, 0.17f, 2.7f, 0.69f, 3.78f, 1.51f)
                arcTo(5.55f, 5.55f, 0f, false, true, 30f, 19f)
                curveToRelative(0f, 1.75f, -0.58f, 3.3f, -1.84f, 4.4f)
                curveTo(26.92f, 24.48f, 25.15f, 25f, 23f, 25f)
                horizontalLineTo(9f)
                curveToRelative(-2.7f, 0f, -4.52f, -0.82f, -5.63f, -2.1f)
                arcTo(5.9f, 5.9f, 0f, false, true, 2f, 19f)
                curveToRelative(0f, -2.36f, 1.93f, -5.53f, 6.06f, -5.95f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, 1.8f, -4.3f)
                close()
            }
        }.build()
        return _Cloud32!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud32: ImageVector? = null
