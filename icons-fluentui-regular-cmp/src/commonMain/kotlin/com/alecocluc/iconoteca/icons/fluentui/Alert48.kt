package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Alert48: ImageVector
    get() {
        if (_Alert48 != null) {
            return _Alert48!!
        }
        _Alert48 = ImageVector.Builder(
            name = "Alert48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 19f)
                verticalLineToRelative(8.75f)
                curveToRelative(0f, 0.17f, -0.04f, 0.35f, -0.1f, 0.5f)
                lineTo(8.63f, 34.5f)
                horizontalLineToRelative(30.72f)
                lineToRelative(-2.75f, -6.25f)
                curveToRelative(-0.07f, -0.15f, -0.11f, -0.33f, -0.11f, -0.5f)
                verticalLineTo(19f)
                arcToRelative(12.5f, 12.5f, 0f, true, false, -25f, 0f)
                close()
                moveTo(18f, 37f)
                horizontalLineTo(8.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.05f, -3.16f)
                lineTo(9f, 27.5f)
                verticalLineTo(19f)
                arcToRelative(15f, 15f, 0f, false, true, 30f, 0f)
                verticalLineToRelative(8.49f)
                lineToRelative(2.8f, 6.35f)
                arcTo(2.25f, 2.25f, 0f, false, true, 39.75f, 37f)
                horizontalLineTo(30f)
                verticalLineToRelative(1f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(9.5f, 0f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(1f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _Alert48!!
    }

@Suppress("ObjectPropertyName")
private var _Alert48: ImageVector? = null
