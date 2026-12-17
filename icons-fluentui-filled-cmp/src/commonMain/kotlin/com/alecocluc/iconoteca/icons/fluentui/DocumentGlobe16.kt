package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentGlobe16: ImageVector
    get() {
        if (_DocumentGlobe16 != null) {
            return _DocumentGlobe16!!
        }
        _DocumentGlobe16 = ImageVector.Builder(
            name = "DocumentGlobe16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12f)
                arcToRelative(8.9f, 8.9f, 0f, false, true, -0.55f, 2.85f)
                curveToRelative(-0.16f, 0.42f, -0.35f, 0.72f, -0.53f, 0.91f)
                curveToRelative(-0.18f, 0.2f, -0.32f, 0.24f, -0.42f, 0.24f)
                curveToRelative(-0.09f, 0f, -0.23f, -0.05f, -0.41f, -0.24f)
                curveToRelative(-0.18f, -0.19f, -0.37f, -0.5f, -0.54f, -0.91f)
                arcTo(8.9f, 8.9f, 0f, false, true, 3.01f, 12f)
                horizontalLineTo(6f)
                close()
                moveTo(2f, 12f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, 0.82f, 3.68f)
                arcTo(4.5f, 4.5f, 0f, false, true, 0.03f, 12f)
                horizontalLineToRelative(1.98f)
                close()
                moveToRelative(6.97f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -2.8f, 3.68f)
                lineToRelative(0.2f, -0.46f)
                curveToRelative(0.35f, -0.86f, 0.57f, -1.99f, 0.61f, -3.22f)
                horizontalLineToRelative(1.99f)
                close()
                moveTo(9f, 4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.74f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 6.02f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
                close()
                moveTo(2.83f, 7.32f)
                lineToRelative(-0.2f, 0.46f)
                arcTo(9.93f, 9.93f, 0f, false, false, 2f, 11f)
                horizontalLineTo(0.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 2.8f, -3.68f)
                close()
                moveTo(4.5f, 7f)
                curveToRelative(0.1f, 0f, 0.24f, 0.05f, 0.42f, 0.24f)
                reflectiveCurveToRelative(0.37f, 0.5f, 0.53f, 0.91f)
                curveToRelative(0.3f, 0.73f, 0.5f, 1.72f, 0.54f, 2.85f)
                horizontalLineTo(3.01f)
                arcToRelative(8.9f, 8.9f, 0f, false, true, 0.54f, -2.85f)
                curveToRelative(0.17f, -0.42f, 0.36f, -0.72f, 0.54f, -0.91f)
                curveToRelative(0.18f, -0.2f, 0.32f, -0.24f, 0.41f, -0.24f)
                close()
                moveToRelative(1.67f, 0.32f)
                curveToRelative(1.51f, 0.6f, 2.62f, 2f, 2.8f, 3.68f)
                horizontalLineTo(7f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, -0.82f, -3.68f)
                close()
                moveTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                close()
            }
        }.build()
        return _DocumentGlobe16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentGlobe16: ImageVector? = null
