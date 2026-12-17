package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowInprivate20: ImageVector
    get() {
        if (_WindowInprivate20 != null) {
            return _WindowInprivate20!!
        }
        _WindowInprivate20 = ImageVector.Builder(
            name = "WindowInprivate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(16f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1.3f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.1f, 0.2f, 0.15f, 0.41f, 0.15f, 0.64f)
                close()
                moveToRelative(-0.85f, -1.35f)
                lineTo(13.29f, 6f)
                horizontalLineToRelative(-2.82f)
                lineToRelative(2f, -2f)
                horizontalLineToRelative(2.03f)
                curveToRelative(0.23f, 0f, 0.45f, 0.05f, 0.65f, 0.15f)
                close()
                moveTo(11.05f, 4f)
                lineToRelative(-2f, 2f)
                horizontalLineTo(6.22f)
                lineToRelative(2f, -2f)
                horizontalLineToRelative(2.83f)
                close()
                moveTo(6.81f, 4f)
                lineToRelative(-2f, 2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineToRelative(1.3f)
                close()
                moveTo(4f, 8.23f)
                lineTo(5.22f, 7f)
                horizontalLineToRelative(2.83f)
                lineTo(4f, 11.05f)
                verticalLineTo(8.23f)
                close()
                moveTo(9.47f, 7f)
                horizontalLineToRelative(2.82f)
                lineToRelative(-8.14f, 8.15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineToRelative(-2.03f)
                lineTo(9.47f, 7f)
                close()
                moveToRelative(4.24f, 0f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.54f)
                lineTo(7.54f, 16f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.14f)
                lineTo(13.71f, 7f)
                close()
                moveTo(16f, 8.95f)
                verticalLineToRelative(2.83f)
                lineTo(11.78f, 16f)
                horizontalLineTo(8.95f)
                lineTo(16f, 8.95f)
                close()
                moveToRelative(0f, 4.25f)
                verticalLineToRelative(1.3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.3f)
                lineToRelative(2.8f, -2.8f)
                close()
            }
        }.build()
        return _WindowInprivate20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowInprivate20: ImageVector? = null
