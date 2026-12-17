package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkDismiss24: ImageVector
    get() {
        if (_LinkDismiss24 != null) {
            return _LinkDismiss24!!
        }
        _LinkDismiss24 = ImageVector.Builder(
            name = "LinkDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.11f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.2f, 7f)
                horizontalLineToRelative(2.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.11f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, -0.25f, -10f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(17f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, 4.43f, 7.32f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.3f, -0.76f)
                arcTo(3.5f, 3.5f, 0f, false, false, 17.2f, 6.5f)
                lineTo(17f, 6.5f)
                horizontalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.11f, -1.5f)
                horizontalLineTo(17f)
                close()
                moveTo(7f, 9.25f)
                horizontalLineToRelative(10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(7f)
                close()
                moveToRelative(16f, 8.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _LinkDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkDismiss24: ImageVector? = null
