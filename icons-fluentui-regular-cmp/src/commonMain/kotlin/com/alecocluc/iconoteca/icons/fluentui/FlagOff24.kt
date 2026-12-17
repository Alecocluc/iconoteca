package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagOff24: ImageVector
    get() {
        if (_FlagOff24 != null) {
            return _FlagOff24!!
        }
        _FlagOff24 = ImageVector.Builder(
            name = "FlagOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.5f, 2.5f)
                lineToRelative(18f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-5.06f, -5.06f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(5.12f)
                lineTo(1.44f, 3.56f)
                arcTo(0.75f, 0.75f, 0f, true, true, 2.5f, 2.5f)
                close()
                moveToRelative(2.62f, 0.5f)
                horizontalLineToRelative(15.13f)
                curveToRelative(0.62f, 0f, 0.98f, 0.7f, 0.6f, 1.2f)
                lineTo(16.7f, 9.75f)
                lineToRelative(4.16f, 5.55f)
                curveToRelative(0.38f, 0.5f, 0.02f, 1.2f, -0.6f, 1.2f)
                horizontalLineToRelative(-1.63f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(1.63f)
                lineToRelative(-3.6f, -4.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.9f)
                lineToRelative(3.6f, -4.8f)
                horizontalLineTo(6.62f)
                lineTo(5.12f, 3f)
                close()
                moveTo(4.5f, 6.62f)
                verticalLineTo(15f)
                horizontalLineToRelative(8.38f)
                lineTo(4.5f, 6.62f)
                close()
            }
        }.build()
        return _FlagOff24!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff24: ImageVector? = null
