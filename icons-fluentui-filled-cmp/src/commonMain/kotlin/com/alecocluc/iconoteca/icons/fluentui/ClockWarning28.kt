package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockWarning28: ImageVector
    get() {
        if (_ClockWarning28 != null) {
            return _ClockWarning28!!
        }
        _ClockWarning28 = ImageVector.Builder(
            name = "ClockWarning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.16f, 14.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.68f, 0f)
                lineToRelative(5f, 9.99f)
                curveToRelative(0.5f, 1f, -0.22f, 2.18f, -1.34f, 2.18f)
                horizontalLineToRelative(-10f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.18f)
                lineToRelative(5f, -10f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 0.95f, 23.96f)
                curveToRelative(0.1f, -0.51f, 0.04f, -1.07f, -0.22f, -1.6f)
                lineToRelative(-5f, -9.98f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, -4.46f, 0f)
                lineToRelative(-2.24f, 4.48f)
                arcTo(12f, 12f, 0f, false, true, 14f, 2f)
                close()
                moveTo(7.5f, 24f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(5.75f, -10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _ClockWarning28!!
    }

@Suppress("ObjectPropertyName")
private var _ClockWarning28: ImageVector? = null
