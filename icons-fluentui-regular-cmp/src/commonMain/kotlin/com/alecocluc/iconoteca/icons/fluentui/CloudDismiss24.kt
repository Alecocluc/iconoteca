package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudDismiss24: ImageVector
    get() {
        if (_CloudDismiss24 != null) {
            return _CloudDismiss24!!
        }
        _CloudDismiss24 = ImageVector.Builder(
            name = "CloudDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(3.58f)
                arcToRelative(6.55f, 6.55f, 0f, false, false, -0.06f, 1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.05f, 4.97f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -1.8f, -1.85f)
                arcTo(3f, 3f, 0f, false, false, 17.5f, 9.5f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.71f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 4.5f)
                close()
                moveToRelative(10f, 12f)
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
        return _CloudDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDismiss24: ImageVector? = null
