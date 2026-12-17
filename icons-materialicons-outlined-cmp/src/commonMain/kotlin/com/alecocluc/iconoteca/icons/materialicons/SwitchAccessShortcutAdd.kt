package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SwitchAccessShortcutAdd: ImageVector
    get() {
        if (_SwitchAccessShortcutAdd != null) {
            return _SwitchAccessShortcutAdd!!
        }
        _SwitchAccessShortcutAdd = ImageVector.Builder(
            name = "SwitchAccessShortcutAdd",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.06f, 8.94f)
                lineTo(5f, 8f)
                lineToRelative(2.06f, -0.94f)
                lineTo(8f, 5f)
                lineToRelative(0.94f, 2.06f)
                lineTo(11f, 8f)
                lineToRelative(-2.06f, 0.94f)
                lineTo(8f, 11f)
                lineToRelative(-0.94f, -2.06f)
                close()
                moveTo(8f, 21f)
                lineToRelative(0.94f, -2.06f)
                lineTo(11f, 18f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(8f, 15f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(5f, 18f)
                lineToRelative(2.06f, 0.94f)
                lineTo(8f, 21f)
                close()
                moveToRelative(-3.63f, -8.63f)
                lineTo(3f, 13f)
                lineToRelative(1.37f, 0.63f)
                lineTo(5f, 15f)
                lineToRelative(0.63f, -1.37f)
                lineTo(7f, 13f)
                lineToRelative(-1.37f, -0.63f)
                lineTo(5f, 11f)
                lineToRelative(-0.63f, 1.37f)
                close()
                moveTo(12f, 12f)
                curveToRelative(0f, -3.09f, 1.38f, -5.94f, 3.44f, -8f)
                horizontalLineTo(12f)
                verticalLineTo(2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5.28f)
                curveToRelative(-1.8f, 1.74f, -3f, 4.2f, -3f, 6.72f)
                curveToRelative(0f, 3.32f, 2.1f, 6.36f, 5f, 7.82f)
                verticalLineTo(22f)
                curveToRelative(-4.09f, -1.59f, -7f, -5.65f, -7f, -10f)
                close()
                moveToRelative(12f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _SwitchAccessShortcutAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccessShortcutAdd: ImageVector? = null
