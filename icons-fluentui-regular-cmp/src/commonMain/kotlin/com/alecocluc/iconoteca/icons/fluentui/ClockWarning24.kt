package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockWarning24: ImageVector
    get() {
        if (_ClockWarning24 != null) {
            return _ClockWarning24!!
        }
        _ClockWarning24 = ImageVector.Builder(
            name = "ClockWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.16f, 12.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.69f, 0f)
                lineToRelative(4f, 8f)
                curveToRelative(0.5f, 1f, -0.23f, 2.17f, -1.35f, 2.17f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.17f)
                lineToRelative(4f, -8f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 0.96f, 19.95f)
                curveToRelative(0.1f, -0.48f, 0.04f, -1f, -0.19f, -1.49f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -9.12f, -6.85f)
                lineToRelative(-0.98f, 1.98f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveTo(6.5f, 20f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(4.75f, -9f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ClockWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockWarning24: ImageVector? = null
