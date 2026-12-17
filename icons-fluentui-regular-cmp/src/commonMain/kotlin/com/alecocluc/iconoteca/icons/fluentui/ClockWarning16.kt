package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockWarning16: ImageVector
    get() {
        if (_ClockWarning16 != null) {
            return _ClockWarning16!!
        }
        _ClockWarning16 = ImageVector.Builder(
            name = "ClockWarning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.6f, 7.55f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(3.5f, 7f)
                arcTo(1f, 1f, 0f, false, true, 8f, 16f)
                horizontalLineTo(1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.45f)
                lineToRelative(3.5f, -7f)
                close()
                moveTo(4.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(9f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 0.72f, 13.96f)
                lineTo(9.24f, 13f)
                arcTo(6f, 6f, 0f, true, false, 3f, 6.67f)
                curveToRelative(-0.11f, 0.12f, -0.22f, 0.27f, -0.3f, 0.44f)
                lineToRelative(-0.59f, 1.18f)
                arcTo(7f, 7f, 0f, false, true, 9f, 0f)
                close()
                moveTo(4.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(4f, -6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ClockWarning16!!
    }

@Suppress("ObjectPropertyName")
private var _ClockWarning16: ImageVector? = null
