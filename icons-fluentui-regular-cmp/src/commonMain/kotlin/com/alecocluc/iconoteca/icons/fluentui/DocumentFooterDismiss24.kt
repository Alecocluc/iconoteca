package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentFooterDismiss24: ImageVector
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
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(18.21f, 6.5f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(17.5f, 5.79f)
                lineToRelative(-1.65f, -1.64f)
                close()
                moveToRelative(2.65f, 15.6f)
                verticalLineToRelative(-6.83f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, 1.5f, -0.42f)
                verticalLineToRelative(7.24f)
                curveToRelative(0f, 1.2f, -0.93f, 2.17f, -2.1f, 2.25f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.25f, -2.1f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.06f, 4.92f, 2.09f, 6.1f, 2f)
                horizontalLineToRelative(6.71f)
                curveToRelative(-0.42f, 0.44f, -0.79f, 0.94f, -1.07f, 1.5f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.37f, 0f, -0.69f, 0.28f, -0.74f, 0.64f)
                verticalLineToRelative(15.6f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.64f, 0.75f)
                horizontalLineToRelative(11.6f)
                curveToRelative(0.39f, 0f, 0.7f, -0.28f, 0.75f, -0.64f)
                verticalLineToRelative(-0.1f)
                close()
                moveTo(8.5f, 16f)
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
