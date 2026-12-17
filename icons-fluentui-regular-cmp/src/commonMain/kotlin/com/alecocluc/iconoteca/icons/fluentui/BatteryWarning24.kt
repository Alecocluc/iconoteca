package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BatteryWarning24: ImageVector
    get() {
        if (_BatteryWarning24 != null) {
            return _BatteryWarning24!!
        }
        _BatteryWarning24 = ImageVector.Builder(
            name = "BatteryWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.24f, 11.2f)
                curveToRelative(0.24f, 0.13f, 0.43f, 0.32f, 0.56f, 0.56f)
                lineToRelative(4f, 7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11.5f, 21f)
                horizontalLineTo(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -2.25f)
                lineToRelative(4f, -7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.05f, -0.55f)
                close()
                moveTo(7.5f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(17f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-3.47f)
                lineToRelative(-0.86f, -1.5f)
                horizontalLineTo(17f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineTo(5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(5.59f)
                lineToRelative(-1.14f, 1.98f)
                arcTo(2.99f, 2.99f, 0f, false, true, 2f, 15f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-9.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineTo(16.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.99f, 0f)
                verticalLineTo(13.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.41f)
                close()
            }
        }.build()
        return _BatteryWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryWarning24: ImageVector? = null
