package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicSync48: ImageVector
    get() {
        if (_MicSync48 != null) {
            return _MicSync48!!
        }
        _MicSync48 = ImageVector.Builder(
            name = "MicSync48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35f, 24f)
                arcToRelative(11f, 11f, 0f, true, true, 0f, 22f)
                arcToRelative(11f, 11f, 0f, false, true, 0f, -22f)
                close()
                moveTo(9.25f, 22.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                arcTo(11.5f, 11.5f, 0f, false, false, 22f, 35.25f)
                curveToRelative(0.03f, 1.68f, 0.39f, 3.29f, 1f, 4.76f)
                verticalLineToRelative(2.74f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-5.08f)
                arcTo(14f, 14f, 0f, false, true, 8f, 23.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(29f, 37f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-0.6f)
                arcToRelative(7f, 7f, 0f, false, false, 9.95f, 0.05f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, -1.41f)
                arcToRelative(5f, 5f, 0f, false, true, -7.11f, -0.04f)
                horizontalLineTo(32f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(6.7f, -9.46f)
                arcToRelative(7f, 7f, 0f, false, false, -5.65f, 2.01f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 1.41f)
                arcToRelative(5f, 5f, 0f, false, true, 7.11f, 0.04f)
                horizontalLineTo(38f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.6f)
                arcToRelative(7f, 7f, 0f, false, false, -4.3f, -2.06f)
                close()
                moveTo(22f, 4f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(11f)
                curveToRelative(-0.9f, 0.37f, -1.74f, 0.84f, -2.52f, 1.4f)
                lineToRelative(0.02f, -0.4f)
                verticalLineTo(12f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 6.79f, 5.35f)
                curveToRelative(-0.4f, 0.83f, -0.72f, 1.72f, -0.94f, 2.64f)
                lineTo(22f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(12f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
            }
        }.build()
        return _MicSync48!!
    }

@Suppress("ObjectPropertyName")
private var _MicSync48: ImageVector? = null
