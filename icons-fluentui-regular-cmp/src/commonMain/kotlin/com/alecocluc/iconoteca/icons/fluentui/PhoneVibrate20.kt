package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneVibrate20: ImageVector
    get() {
        if (_PhoneVibrate20 != null) {
            return _PhoneVibrate20!!
        }
        _PhoneVibrate20 = ImageVector.Builder(
            name = "PhoneVibrate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(7f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveTo(6f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                close()
                moveTo(2.92f, 7.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.84f, 0.56f)
                lineToRelative(0.38f, 0.57f)
                curveToRelative(0.29f, 0.42f, 0.32f, 0.97f, 0.1f, 1.43f)
                curveToRelative(-0.4f, 0.78f, -0.34f, 1.7f, 0.14f, 2.43f)
                lineToRelative(0.38f, 0.57f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.84f, -0.56f)
                lineToRelative(-0.38f, -0.57f)
                arcToRelative(1.43f, 1.43f, 0f, false, true, -0.1f, -1.43f)
                curveToRelative(0.4f, -0.78f, 0.34f, -1.7f, -0.14f, -2.43f)
                lineToRelative(-0.38f, -0.57f)
                close()
                moveToRelative(13.3f, -0.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.14f)
                lineToRelative(0.38f, 0.57f)
                curveToRelative(0.48f, 0.73f, 0.54f, 1.65f, 0.15f, 2.43f)
                curveToRelative(-0.23f, 0.46f, -0.2f, 1f, 0.09f, 1.43f)
                lineToRelative(0.38f, 0.57f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.84f, 0.56f)
                lineToRelative(-0.38f, -0.57f)
                arcToRelative(2.43f, 2.43f, 0f, false, true, -0.15f, -2.43f)
                curveToRelative(0.23f, -0.46f, 0.2f, -1f, -0.09f, -1.43f)
                lineToRelative(-0.38f, -0.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, -0.7f)
                close()
            }
        }.build()
        return _PhoneVibrate20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneVibrate20: ImageVector? = null
