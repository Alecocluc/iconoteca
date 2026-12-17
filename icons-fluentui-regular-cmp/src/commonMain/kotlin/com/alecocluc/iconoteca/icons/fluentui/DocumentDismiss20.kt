package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentDismiss20: ImageVector
    get() {
        if (_DocumentDismiss20 != null) {
            return _DocumentDismiss20!!
        }
        _DocumentDismiss20 = ImageVector.Builder(
            name = "DocumentDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5.2f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3.6f)
                curveToRelative(-0.18f, 0.36f, -0.4f, 0.7f, -0.66f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.8f, 5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                close()
                moveTo(8.67f, 17.68f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -6.36f, -6.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.36f, 6.36f)
                close()
                moveToRelative(-4.95f, -4.95f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineTo(5.5f, 13.8f)
                lineToRelative(1.06f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(6.22f, 14.5f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.71f, 0.7f)
                lineTo(5.5f, 15.22f)
                lineToRelative(-1.06f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.71f)
                lineToRelative(1.05f, -1.06f)
                lineToRelative(-1.06f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _DocumentDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentDismiss20: ImageVector? = null
