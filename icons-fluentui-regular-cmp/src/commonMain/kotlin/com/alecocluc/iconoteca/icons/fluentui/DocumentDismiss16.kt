package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentDismiss16: ImageVector
    get() {
        if (_DocumentDismiss16 != null) {
            return _DocumentDismiss16!!
        }
        _DocumentDismiss16 = ImageVector.Builder(
            name = "DocumentDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.91f, 2.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8.66f)
                curveToRelative(0.4f, -0.28f, 0.77f, -0.62f, 1.08f, -1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.02f)
                curveToRelative(-0.34f, 0.03f, -0.68f, 0.1f, -1f, 0.19f)
                verticalLineTo(3f)
                close()
                moveToRelative(6.5f, 2f)
                horizontalLineToRelative(2.3f)
                lineTo(10f, 2.2f)
                verticalLineToRelative(2.3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveTo(2.32f, 7.32f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 6.36f, 6.36f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.36f, -6.36f)
                close()
                moveToRelative(4.95f, 4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(5.5f, 11.2f)
                lineToRelative(-1.06f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.05f, -1.07f)
                lineToRelative(-1.06f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(5.5f, 9.78f)
                lineToRelative(1.06f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(6.22f, 10.5f)
                lineToRelative(1.06f, 1.06f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                close()
            }
        }.build()
        return _DocumentDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentDismiss16: ImageVector? = null
