package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PasswordClock16: ImageVector
    get() {
        if (_PasswordClock16 != null) {
            return _PasswordClock16!!
        }
        _PasswordClock16 = ImageVector.Builder(
            name = "PasswordClock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, -7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(2.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(1.67f, 3f, 1f, 3.67f, 1f, 4.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.7f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 0f, 8.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2.5f, 2f)
                horizontalLineToRelative(9f)
                close()
                moveTo(4.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-0.65f, -0.64f)
                lineToRelative(-0.65f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(0.65f, -0.64f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                lineToRelative(0.35f, 0.35f)
                curveToRelative(-0.29f, 0.18f, -0.55f, 0.39f, -0.8f, 0.62f)
                lineTo(7.5f, 7.2f)
                lineToRelative(-0.65f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(0.65f, -0.64f)
                close()
            }
        }.build()
        return _PasswordClock16!!
    }

@Suppress("ObjectPropertyName")
private var _PasswordClock16: ImageVector? = null
