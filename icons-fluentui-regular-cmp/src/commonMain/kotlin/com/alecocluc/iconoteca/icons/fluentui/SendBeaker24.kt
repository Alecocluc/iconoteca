package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendBeaker24: ImageVector
    get() {
        if (_SendBeaker24 != null) {
            return _SendBeaker24!!
        }
        _SendBeaker24 = ImageVector.Builder(
            name = "SendBeaker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 11.09f)
                lineTo(4.4f, 4.3f)
                lineTo(7.01f, 11f)
                horizontalLineToRelative(6.63f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.27f, 0.7f, -0.64f, 0.75f)
                horizontalLineTo(7.01f)
                lineToRelative(-2.6f, 6.71f)
                lineToRelative(9.7f, -4.85f)
                curveToRelative(0.2f, 0.53f, 0.64f, 0.93f, 1.19f, 1.08f)
                lineTo(3.33f, 21.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -0.84f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(3.4f, -8.73f)
                lineToRelative(-3.4f, -8.73f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, 0.1f, -0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.94f, -0.21f)
                lineToRelative(18f, 9f)
                curveToRelative(0.36f, 0.18f, 0.5f, 0.61f, 0.35f, 0.97f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.44f, -0.05f)
                horizontalLineToRelative(-1.43f)
                lineTo(18f, 11.09f)
                close()
                moveToRelative(-2.25f, 3.41f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(2.7f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, 0.99f)
                lineToRelative(-0.47f, 0.81f)
                horizontalLineToRelative(5.46f)
                lineToRelative(-0.47f, -0.81f)
                arcToRelative(2f, 2f, 0f, false, true, -0.26f, -1f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(15.2f, 20f)
                lineToRelative(-1f, 1.76f)
                arcTo(1.5f, 1.5f, 0f, false, false, 15.5f, 24f)
                horizontalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.24f)
                lineToRelative(-1f, -1.76f)
                horizontalLineToRelative(-6.6f)
                close()
            }
        }.build()
        return _SendBeaker24!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker24: ImageVector? = null
