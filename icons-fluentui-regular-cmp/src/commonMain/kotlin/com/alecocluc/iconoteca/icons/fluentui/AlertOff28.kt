package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertOff28: ImageVector
    get() {
        if (_AlertOff28 != null) {
            return _AlertOff28!!
        }
        _AlertOff28 = ImageVector.Builder(
            name = "AlertOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.26f, 4.26f)
                arcToRelative(8.46f, 8.46f, 0f, false, false, -0.98f, 3.96f)
                verticalLineToRelative(4.61f)
                lineToRelative(-1.42f, 3.65f)
                lineToRelative(-0.04f, 0.12f)
                arcToRelative(1.28f, 1.28f, 0f, false, false, 1.23f, 1.62f)
                horizontalLineToRelative(5.23f)
                verticalLineToRelative(0.2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 7f, -0.2f)
                horizontalLineToRelative(2.94f)
                lineToRelative(4.28f, 4.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(18.94f, 20f)
                horizontalLineTo(5.6f)
                lineToRelative(1.35f, -3.47f)
                lineToRelative(0.03f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.02f, -0.18f)
                verticalLineToRelative(-4.99f)
                curveToRelative(0.03f, -0.92f, 0.24f, -1.8f, 0.6f, -2.6f)
                lineTo(18.94f, 20f)
                close()
                moveTo(16f, 21.65f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, -0.15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(0.15f)
                close()
                moveTo(8.34f, 5.15f)
                lineTo(9.4f, 6.23f)
                arcTo(7f, 7f, 0f, false, true, 21f, 11.5f)
                verticalLineToRelative(4.85f)
                lineToRelative(0.05f, 0.17f)
                lineToRelative(0.86f, 2.2f)
                lineToRelative(2f, 2f)
                curveToRelative(0.06f, -0.15f, 0.1f, -0.32f, 0.1f, -0.5f)
                lineToRelative(-0.02f, -0.16f)
                curveToRelative(-0.01f, -0.1f, -0.04f, -0.2f, -0.07f, -0.3f)
                lineTo(22.5f, 16.1f)
                verticalLineTo(11.25f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -14.16f, -6.1f)
                close()
            }
        }.build()
        return _AlertOff28!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff28: ImageVector? = null
