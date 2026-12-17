package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandPoint20: ImageVector
    get() {
        if (_HandPoint20 != null) {
            return _HandPoint20!!
        }
        _HandPoint20 = ImageVector.Builder(
            name = "HandPoint20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.73f, 0.44f)
                lineTo(6.22f, 9.87f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, -3.16f, 0.67f)
                curveToRelative(4.35f, 1.9f, 6.16f, 3.7f, 7.02f, 5.28f)
                curveToRelative(0.42f, 0.78f, 1.15f, 1.27f, 1.88f, 1.16f)
                lineToRelative(2.87f, -0.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.25f, -1.11f)
                lineToRelative(0.82f, -3.25f)
                arcToRelative(3f, 3f, 0f, false, false, -2.46f, -3.7f)
                lineToRelative(-3.01f, -0.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveTo(8f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(3.14f)
                lineToRelative(2.58f, 0.38f)
                arcToRelative(4f, 4f, 0f, false, true, 3.3f, 4.94f)
                lineToRelative(-0.83f, 3.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.08f, 1.87f)
                lineToRelative(-2.87f, 0.4f)
                curveToRelative(-1.29f, 0.17f, -2.36f, -0.68f, -2.9f, -1.69f)
                curveToRelative(-0.72f, -1.3f, -2.34f, -3.02f, -6.67f, -4.9f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, -0.37f, -1.31f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, 4.53f, -1.1f)
                lineToRelative(1.31f, 0.7f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _HandPoint20!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint20: ImageVector? = null
