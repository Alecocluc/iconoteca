package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeleteDismiss28: ImageVector
    get() {
        if (_DeleteDismiss28 != null) {
            return _DeleteDismiss28!!
        }
        _DeleteDismiss28 = ImageVector.Builder(
            name = "DeleteDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                horizontalLineToRelative(5f)
                close()
                moveTo(10f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                horizontalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.31f)
                lineToRelative(-0.5f, 6.1f)
                curveToRelative(-0.47f, -0.2f, -0.97f, -0.36f, -1.48f, -0.46f)
                lineToRelative(0.47f, -5.64f)
                horizontalLineTo(6.57f)
                lineToRelative(1.2f, 14.48f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.74f, 2.52f)
                horizontalLineToRelative(2.64f)
                curveToRelative(0.35f, 0.55f, 0.77f, 1.06f, 1.25f, 1.5f)
                horizontalLineToRelative(-3.89f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.23f, -3.9f)
                lineTo(5.06f, 7.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(10f)
                close()
                moveToRelative(16f, 14.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6.5f, -0.7f)
                lineToRelative(-2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.64f, -2.65f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                close()
            }
        }.build()
        return _DeleteDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteDismiss28: ImageVector? = null
