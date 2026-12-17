package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFooterDismiss24: ImageVector
    get() {
        if (_DocumentFooterDismiss24 != null) {
            return _DocumentFooterDismiss24!!
        }
        _DocumentFooterDismiss24 = ImageVector.Builder(
            name = "DocumentFooterDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.14f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.71f)
                lineTo(18.21f, 6.5f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(17.5f, 5.79f)
                lineToRelative(-1.64f, -1.64f)
                close()
                moveTo(17.5f, 13f)
                curveToRelative(0.89f, 0f, 1.73f, -0.17f, 2.5f, -0.5f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 1.2f, -0.93f, 2.17f, -2.1f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.93f, -2.24f, -2.1f)
                lineTo(4f, 19.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.92f, -2.17f, 2.1f, -2.25f)
                horizontalLineTo(12.82f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 4.69f, 11f)
                close()
                moveToRelative(-9f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _DocumentFooterDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFooterDismiss24: ImageVector? = null
