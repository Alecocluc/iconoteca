package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendBeaker32: ImageVector
    get() {
        if (_SendBeaker32 != null) {
            return _SendBeaker32!!
        }
        _SendBeaker32 = ImageVector.Builder(
            name = "SendBeaker32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.08f, 2.97f)
                lineTo(5.95f, 15f)
                lineTo(2.08f, 27.04f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.8f)
                lineToRelative(16.32f, -8.16f)
                verticalLineToRelative(-0.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.66f, -1.18f)
                lineToRelative(-14.5f, 7.25f)
                lineTo(7.73f, 16f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7.73f)
                lineTo(4.34f, 3.48f)
                lineToRelative(0.15f, 0.08f)
                lineToRelative(0.06f, 0.03f)
                lineToRelative(24f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.79f)
                lineTo(25f, 11.58f)
                lineTo(4.17f, 1.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 1.8f)
                close()
                moveTo(21f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4.66f)
                arcToRelative(3f, 3f, 0f, false, true, -0.44f, 1.56f)
                lineToRelative(-0.47f, 0.78f)
                horizontalLineToRelative(7.82f)
                lineToRelative(-0.47f, -0.78f)
                arcToRelative(3f, 3f, 0f, false, true, -0.44f, -1.56f)
                verticalLineTo(19f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(-1.7f, 11.96f)
                lineToRelative(0.88f, -1.46f)
                horizontalLineToRelative(9.64f)
                lineToRelative(0.88f, 1.46f)
                arcTo(2f, 2f, 0f, false, true, 29f, 32f)
                horizontalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.7f, -3.04f)
                close()
            }
        }.build()
        return _SendBeaker32!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker32: ImageVector? = null
