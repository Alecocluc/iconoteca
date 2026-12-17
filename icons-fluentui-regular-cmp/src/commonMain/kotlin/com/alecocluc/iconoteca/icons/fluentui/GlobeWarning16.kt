package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeWarning16: ImageVector
    get() {
        if (_GlobeWarning16 != null) {
            return _GlobeWarning16!!
        }
        _GlobeWarning16 = ImageVector.Builder(
            name = "GlobeWarning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 4.38f, 5.78f)
                lineToRelative(0.7f, -1.4f)
                arcTo(6.2f, 6.2f, 0f, false, true, 6.43f, 11f)
                horizontalLineToRelative(1.34f)
                lineToRelative(0.5f, -1.01f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(10.94f, 10.94f, 0f, false, true, 0f, -4f)
                horizontalLineToRelative(3.65f)
                curveToRelative(0.05f, 0.24f, 0.08f, 0.5f, 0.11f, 0.76f)
                curveToRelative(0.25f, -0.32f, 0.57f, -0.54f, 0.92f, -0.65f)
                lineTo(10.84f, 6f)
                horizontalLineToRelative(1.74f)
                curveToRelative(0.07f, 0.14f, 0.12f, 0.28f, 0.17f, 0.43f)
                curveToRelative(0.22f, 0.17f, 0.4f, 0.4f, 0.54f, 0.68f)
                lineToRelative(0.7f, 1.37f)
                lineTo(14f, 8f)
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
                moveToRelative(0.64f, 4.15f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 8f, 16f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(12f, 9.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _GlobeWarning16!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeWarning16: ImageVector? = null
