package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwitchAccessShortcutAdd: ImageVector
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
                moveTo(21f, 18f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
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
                moveTo(19f, 20.41f)
                arcToRelative(1f, 1f, 0f, false, true, -1.51f, 0.86f)
                curveTo(14.21f, 19.36f, 12f, 15.79f, 12f, 12f)
                curveToRelative(0f, -2.73f, 1.08f, -5.27f, 2.75f, -7.25f)
                lineToRelative(-1.9f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, -0.85f)
                horizontalLineToRelative(5.29f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5.29f)
                curveToRelative(0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f)
                lineToRelative(-1.97f, -1.97f)
                curveTo(14.84f, 7.82f, 14f, 9.88f, 14f, 12f)
                curveToRelative(0f, 3.13f, 1.86f, 6.01f, 4.51f, 7.55f)
                curveToRelative(0.3f, 0.18f, 0.49f, 0.51f, 0.49f, 0.86f)
                close()
            }
        }.build()
        return _SwitchAccessShortcutAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccessShortcutAdd: ImageVector? = null
