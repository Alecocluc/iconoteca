package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudDismiss32: ImageVector
    get() {
        if (_CloudDismiss32 != null) {
            return _CloudDismiss32!!
        }
        _CloudDismiss32 = ImageVector.Builder(
            name = "CloudDismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.4f, 7f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, -1.4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                curveToRelative(-3.62f, 0f, -5f, 2.53f, -5f, 4f)
                curveToRelative(0f, 0.85f, 0.22f, 1.84f, 0.88f, 2.6f)
                curveTo(5.52f, 19.31f, 6.7f, 20f, 9f, 20f)
                horizontalLineToRelative(4.85f)
                curveToRelative(-0.18f, 0.64f, -0.3f, 1.31f, -0.34f, 2f)
                horizontalLineTo(9f)
                curveToRelative(-2.7f, 0f, -4.52f, -0.82f, -5.63f, -2.1f)
                arcTo(5.9f, 5.9f, 0f, false, true, 2f, 16f)
                curveToRelative(0f, -2.36f, 1.93f, -5.53f, 6.06f, -5.95f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, 1.8f, -4.3f)
                arcTo(7.64f, 7.64f, 0f, false, true, 16f, 3f)
                curveToRelative(1.7f, 0f, 3.68f, 0.56f, 5.26f, 1.85f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, 2.7f, 5.2f)
                curveToRelative(1.37f, 0.17f, 2.7f, 0.69f, 3.78f, 1.51f)
                arcTo(5.55f, 5.55f, 0f, false, true, 30f, 16f)
                curveToRelative(0f, 0.46f, -0.04f, 0.91f, -0.12f, 1.34f)
                arcToRelative(9.05f, 9.05f, 0f, false, false, -1.95f, -2.01f)
                arcToRelative(3.66f, 3.66f, 0f, false, false, -1.42f, -2.18f)
                arcTo(5.85f, 5.85f, 0f, false, false, 23f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -2.2f, -0.87f, -3.67f, -2f, -4.6f)
                arcTo(6.46f, 6.46f, 0f, false, false, 16f, 5f)
                curveToRelative(-2.2f, 0f, -3.67f, 0.87f, -4.6f, 2f)
                close()
                moveToRelative(11.1f, 8f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-2.72f, 11.28f)
                lineToRelative(2.72f, -2.72f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.72f, -2.72f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2.72f, 2.72f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.72f, 2.72f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _CloudDismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDismiss32: ImageVector? = null
