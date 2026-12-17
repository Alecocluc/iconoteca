package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendPerson24: ImageVector
    get() {
        if (_SendPerson24 != null) {
            return _SendPerson24!!
        }
        _SendPerson24 = ImageVector.Builder(
            name = "SendPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 11.75f)
                lineTo(2.3f, 3.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.94f, -0.98f)
                lineToRelative(0.1f, 0.04f)
                lineToRelative(18f, 9f)
                curveToRelative(0.51f, 0.26f, 0.54f, 0.97f, 0.1f, 1.29f)
                lineToRelative(-0.1f, 0.05f)
                lineToRelative(-1.31f, 0.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.5f, -0.93f)
                lineToRelative(0.8f, -0.4f)
                lineTo(4.4f, 4.3f)
                lineTo(7.01f, 11f)
                horizontalLineToRelative(6.63f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.27f, 0.7f, -0.64f, 0.75f)
                horizontalLineTo(7.01f)
                lineToRelative(-2.6f, 6.71f)
                lineToRelative(9.8f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.16f, 1.76f)
                lineTo(3.33f, 21.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -0.84f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(3.4f, -8.73f)
                close()
                moveTo(20f, 15.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(13f, 22.44f, 13f, 20.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _SendPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _SendPerson24: ImageVector? = null
