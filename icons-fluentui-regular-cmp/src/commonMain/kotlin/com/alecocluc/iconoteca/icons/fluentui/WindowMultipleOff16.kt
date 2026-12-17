package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowMultipleOff16: ImageVector
    get() {
        if (_WindowMultipleOff16 != null) {
            return _WindowMultipleOff16!!
        }
        _WindowMultipleOff16 = ImageVector.Builder(
            name = "WindowMultipleOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.7f, -1.7f)
                curveToRelative(-0.68f, 0.53f, -1.53f, 0.85f, -2.45f, 0.85f)
                horizontalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineTo(10f)
                curveToRelative(0.65f, 0f, 1.25f, -0.2f, 1.74f, -0.56f)
                lineToRelative(-0.86f, -0.85f)
                curveToRelative(-0.4f, 0.26f, -0.87f, 0.41f, -1.38f, 0.41f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.51f, 0.15f, -0.98f, 0.41f, -1.38f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(13f, 4.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.55f, -0.11f, 1.08f, -0.32f, 1.56f)
                lineToRelative(-0.78f, -0.79f)
                arcTo(3f, 3f, 0f, false, false, 13f, 10f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(-10f, 5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.64f, -0.15f)
                lineTo(4.3f, 5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(9.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.12f, -0.01f, 0.24f, -0.03f, 0.35f)
                lineTo(11f, 8.88f)
                verticalLineTo(5f)
                horizontalLineTo(7.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(4.8f)
                curveToRelative(-0.21f, -0.58f, -0.77f, -1f, -1.42f, -1f)
                horizontalLineTo(5.12f)
                lineToRelative(-0.97f, -0.97f)
                curveTo(4.26f, 2f, 4.38f, 2f, 4.5f, 2f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _WindowMultipleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowMultipleOff16: ImageVector? = null
