package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendBeaker48: ImageVector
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
                moveTo(7.26f, 3.24f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.14f, 2.72f)
                lineToRelative(4f, 12.3f)
                arcTo(2f, 2f, 0f, false, false, 9.7f, 19.6f)
                lineToRelative(15.86f, 2.65f)
                curveToRelative(0.84f, 0.13f, 0.84f, 1.34f, 0f, 1.47f)
                lineTo(9.7f, 26.38f)
                arcToRelative(2f, 2f, 0f, false, false, -1.57f, 1.35f)
                lineTo(4.12f, 40.04f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.14f, 2.71f)
                lineTo(32f, 30.4f)
                verticalLineToRelative(-0.9f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0.25f, -6.49f)
                horizontalLineTo(44f)
                curveToRelative(0f, -0.8f, -0.41f, -1.6f, -1.24f, -2.01f)
                lineTo(7.26f, 3.24f)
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
