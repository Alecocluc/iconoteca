package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentDismiss24: ImageVector
    get() {
        if (_DocumentDismiss24 != null) {
            return _DocumentDismiss24!!
        }
        _DocumentDismiss24 = ImageVector.Builder(
            name = "DocumentDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(5.63f, -10f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(2.81f, 2.8f)
                lineToRelative(2.8f, 2.82f)
                curveToRelative(0.43f, 0.42f, 0.67f, 1f, 0.67f, 1.6f)
                verticalLineToRelative(9.87f)
                curveToRelative(0f, 1.24f, -1.01f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-6.56f)
                curveToRelative(0.43f, -0.44f, 0.79f, -0.95f, 1.08f, -1.5f)
                horizontalLineToRelative(5.48f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(-4.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.25f, -2.1f)
                verticalLineTo(3.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.83f)
                curveToRelative(-0.52f, 0.08f, -1.03f, 0.22f, -1.5f, 0.42f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(5.88f)
                close()
                moveTo(8.85f, 15.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(6.5f, 16.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(7.21f, 17.5f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(4.65f, -7.4f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.75f)
                horizontalLineTo(17.45f)
                lineTo(13.5f, 4.56f)
                verticalLineToRelative(3.2f)
                close()
            }
        }.build()
        return _DocumentDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentDismiss24: ImageVector? = null
