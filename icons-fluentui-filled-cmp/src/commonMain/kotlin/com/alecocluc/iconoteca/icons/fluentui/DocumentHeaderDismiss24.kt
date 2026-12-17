package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeaderDismiss24: ImageVector
    get() {
        if (_DocumentHeaderDismiss24 != null) {
            return _DocumentHeaderDismiss24!!
        }
        _DocumentHeaderDismiss24 = ImageVector.Builder(
            name = "DocumentHeaderDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 2f)
                curveToRelative(1.19f, 0f, 2.16f, 0.92f, 2.24f, 2.1f)
                verticalLineToRelative(7.4f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.8f, 22f)
                horizontalLineTo(6.26f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.93f, -2.24f, -2.1f)
                lineTo(4f, 19.74f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.92f, -2.17f, 2.1f, -2.24f)
                lineTo(6.25f, 2f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(8.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.14f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.71f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.64f, -1.64f)
                close()
            }
        }.build()
        return _DocumentHeaderDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeaderDismiss24: ImageVector? = null
