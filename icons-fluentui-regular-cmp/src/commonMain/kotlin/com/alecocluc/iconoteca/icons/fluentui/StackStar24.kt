package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackStar24: ImageVector
    get() {
        if (_StackStar24 != null) {
            return _StackStar24!!
        }
        _StackStar24 = ImageVector.Builder(
            name = "StackStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 5.85f)
                curveToRelative(0.28f, 0f, 0.54f, 0.16f, 0.67f, 0.41f)
                lineTo(11f, 7.91f)
                lineToRelative(1.6f, 0.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.39f, 1.32f)
                lineToRelative(-1.15f, 0.95f)
                lineToRelative(0.4f, 1.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 0.8f)
                lineToRelative(-1.6f, -1f)
                lineToRelative(-1.6f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.8f)
                lineToRelative(0.4f, -1.8f)
                lineToRelative(-1.15f, -0.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.39f, -1.32f)
                lineTo(8f, 7.9f)
                lineToRelative(0.82f, -1.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.67f, -0.41f)
                close()
                moveTo(4f, 4f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(11f, 1.5f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(4.56f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, 1.5f)
                horizontalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineToRelative(-5f)
                arcTo(2f, 2f, 0f, false, false, 18f, 6.56f)
                verticalLineToRelative(6.94f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(4.56f)
                close()
                moveToRelative(2.5f, 2.5f)
                arcTo(2f, 2f, 0f, false, false, 9f, 20f)
                horizontalLineToRelative(7.25f)
                arcTo(5.75f, 5.75f, 0f, false, false, 22f, 14.25f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, -1.94f)
                verticalLineToRelative(5.19f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineTo(7.06f)
                close()
            }
        }.build()
        return _StackStar24!!
    }

@Suppress("ObjectPropertyName")
private var _StackStar24: ImageVector? = null
