package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentDismiss20: ImageVector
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
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9.74f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 9.2f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveTo(2.32f, 17.68f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 6.36f, -6.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.36f, 6.36f)
                close()
                moveToRelative(1.41f, -4.95f)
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
