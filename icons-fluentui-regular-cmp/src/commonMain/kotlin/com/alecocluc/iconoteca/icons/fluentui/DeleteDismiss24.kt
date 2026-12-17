package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeleteDismiss24: ImageVector
    get() {
        if (_DeleteDismiss24 != null) {
            return _DeleteDismiss24!!
        }
        _DeleteDismiss24 = ImageVector.Builder(
            name = "DeleteDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                horizontalLineToRelative(4f)
                close()
                moveTo(8.5f, 5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                horizontalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.32f)
                lineToRelative(-0.5f, 5.2f)
                curveToRelative(-0.46f, -0.24f, -0.95f, -0.41f, -1.46f, -0.53f)
                lineToRelative(0.45f, -4.67f)
                horizontalLineTo(5.58f)
                lineToRelative(1.15f, 11.97f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.24f, 2.03f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.29f, 0.55f, 0.65f, 1.06f, 1.08f, 1.5f)
                horizontalLineTo(8.97f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.73f, -3.39f)
                lineTo(4.07f, 6.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveTo(22f, 17.5f)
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
        return _DeleteDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteDismiss24: ImageVector? = null
