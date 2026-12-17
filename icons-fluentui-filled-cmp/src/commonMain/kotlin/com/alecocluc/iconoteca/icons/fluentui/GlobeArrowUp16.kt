package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlobeArrowUp16: ImageVector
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
                moveTo(6.12f, 6f)
                arcToRelative(15.73f, 15.73f, 0f, false, false, 0f, 4f)
                horizontalLineToRelative(0.09f)
                arcToRelative(5.51f, 5.51f, 0f, false, true, 3.7f, -3.76f)
                lineTo(9.87f, 6f)
                horizontalLineTo(6.12f)
                close()
                moveTo(5f, 8f)
                curveToRelative(0f, 0.7f, 0.04f, 1.37f, 0.12f, 2f)
                horizontalLineTo(2.34f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 0f, -4f)
                horizontalLineToRelative(2.78f)
                curveTo(5.04f, 6.63f, 5f, 7.3f, 5f, 8f)
                close()
                moveToRelative(0.27f, 3f)
                horizontalLineTo(2.8f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, 3.42f, 2.73f)
                curveToRelative(-0.17f, -0.28f, -0.32f, -0.6f, -0.45f, -0.95f)
                curveToRelative(-0.2f, -0.53f, -0.37f, -1.12f, -0.5f, -1.78f)
                close()
                moveToRelative(4.44f, -6f)
                curveToRelative(-0.11f, -0.53f, -0.25f, -1f, -0.4f, -1.42f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, -0.7f, -1.23f)
                curveTo(8.35f, 2.08f, 8.15f, 2f, 8f, 2f)
                curveToRelative(-0.16f, 0f, -0.36f, 0.08f, -0.6f, 0.35f)
                curveToRelative(-0.25f, 0.26f, -0.49f, 0.68f, -0.7f, 1.23f)
                curveToRelative(-0.16f, 0.42f, -0.3f, 0.9f, -0.4f, 1.42f)
                horizontalLineToRelative(3.4f)
                close()
                moveToRelative(1.02f, 0f)
                curveToRelative(-0.13f, -0.66f, -0.3f, -1.25f, -0.5f, -1.78f)
                arcToRelative(6.18f, 6.18f, 0f, false, false, -0.45f, -0.95f)
                arcTo(6.02f, 6.02f, 0f, false, true, 13.2f, 5f)
                horizontalLineToRelative(-2.47f)
                close()
                moveTo(5.27f, 5f)
                horizontalLineTo(2.8f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, 3.42f, -2.73f)
                curveToRelative(-0.17f, 0.28f, -0.32f, 0.6f, -0.45f, 0.95f)
                curveToRelative(-0.2f, 0.53f, -0.37f, 1.12f, -0.5f, 1.78f)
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
