package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeArrowUp16: ImageVector
    get() {
        if (_GlobeArrowUp16 != null) {
            return _GlobeArrowUp16!!
        }
        _GlobeArrowUp16 = ImageVector.Builder(
            name = "GlobeArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 4.5f, 5.81f)
                arcTo(5.48f, 5.48f, 0f, false, true, 6.2f, 10f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(10.94f, 10.94f, 0f, false, true, 0f, -4f)
                horizontalLineToRelative(3.64f)
                lineToRelative(0.04f, 0.25f)
                curveToRelative(0.32f, -0.1f, 0.65f, -0.17f, 0.98f, -0.21f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.74f)
                lineToRelative(0.05f, 0.12f)
                curveToRelative(0.42f, 0.08f, 0.81f, 0.22f, 1.18f, 0.39f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                close()
                moveToRelative(6f, -5f)
                curveToRelative(0.37f, 0f, 0.88f, 0.36f, 1.31f, 1.32f)
                curveToRelative(0.1f, 0.2f, 0.18f, 0.43f, 0.26f, 0.68f)
                horizontalLineTo(6.43f)
                curveToRelative(0.08f, -0.25f, 0.16f, -0.47f, 0.26f, -0.68f)
                curveTo(7.12f, 3.36f, 7.63f, 3f, 8f, 3f)
                close()
                moveToRelative(-2.22f, 0.9f)
                curveToRelative(-0.15f, 0.34f, -0.29f, 0.7f, -0.4f, 1.1f)
                horizontalLineTo(4f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 2.04f, -1.6f)
                curveToRelative(-0.1f, 0.16f, -0.18f, 0.33f, -0.26f, 0.5f)
                close()
                moveTo(5.16f, 6f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, 0f, 4f)
                horizontalLineTo(3.42f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 0f, -4f)
                horizontalLineToRelative(1.74f)
                close()
                moveToRelative(0.22f, 5f)
                arcToRelative(7.53f, 7.53f, 0f, false, false, 0.66f, 1.6f)
                arcTo(5.02f, 5.02f, 0f, false, true, 4f, 11f)
                horizontalLineToRelative(1.38f)
                close()
                moveToRelative(4.58f, -7.6f)
                curveToRelative(0.81f, 0.35f, 1.52f, 0.9f, 2.04f, 1.6f)
                horizontalLineToRelative(-1.38f)
                arcToRelative(7.53f, 7.53f, 0f, false, false, -0.66f, -1.6f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, -2.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(11f, 10.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.14f)
                close()
            }
        }.build()
        return _GlobeArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeArrowUp16: ImageVector? = null
