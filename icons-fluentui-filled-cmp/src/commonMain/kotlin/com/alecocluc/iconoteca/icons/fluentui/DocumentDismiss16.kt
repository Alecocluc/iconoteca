package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentDismiss16: ImageVector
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
                moveTo(9f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 1f, 4f, 1.67f, 4f, 2.5f)
                verticalLineToRelative(2.7f)
                arcTo(5.5f, 5.5f, 0f, false, true, 8.66f, 15f)
                horizontalLineToRelative(3.84f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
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
