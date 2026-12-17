package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendBeaker48: ImageVector
    get() {
        if (_SendBeaker48 != null) {
            return _SendBeaker48!!
        }
        _SendBeaker48 = ImageVector.Builder(
            name = "SendBeaker48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.13f, 5.96f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.14f, -2.7f)
                lineToRelative(35.49f, 17.73f)
                arcTo(2.22f, 2.22f, 0f, false, true, 44f, 23.01f)
                lineToRelative(-0.25f, -0.01f)
                horizontalLineTo(41.2f)
                lineTo(6.69f, 5.76f)
                lineToRelative(5.22f, 16f)
                horizontalLineToRelative(16.84f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(11.91f)
                lineTo(6.69f, 40.24f)
                lineTo(30f, 28.6f)
                curveToRelative(0.53f, 0.5f, 1.23f, 0.83f, 2f, 0.9f)
                verticalLineToRelative(0.9f)
                lineTo(7.27f, 42.74f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.14f, -2.7f)
                lineTo(9.69f, 23f)
                lineTo(4.13f, 5.96f)
                close()
                moveTo(31f, 26.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineTo(42f)
                verticalLineToRelative(6.27f)
                arcToRelative(5f, 5f, 0f, false, false, 0.77f, 2.67f)
                lineToRelative(0.98f, 1.56f)
                horizontalLineToRelative(-11.5f)
                lineToRelative(0.98f, -1.56f)
                arcToRelative(5f, 5f, 0f, false, false, 0.77f, -2.67f)
                verticalLineTo(27.5f)
                horizontalLineToRelative(-1.75f)
                curveToRelative(-0.7f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(30.98f, 40f)
                lineToRelative(-1.51f, 2.4f)
                arcTo(3f, 3f, 0f, false, false, 32f, 47f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, false, 2.53f, -4.6f)
                lineTo(45.02f, 40f)
                horizontalLineTo(30.98f)
                close()
            }
        }.build()
        return _SendBeaker48!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker48: ImageVector? = null
