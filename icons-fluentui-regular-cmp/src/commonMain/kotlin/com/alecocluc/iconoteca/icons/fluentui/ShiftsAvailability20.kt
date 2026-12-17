package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShiftsAvailability20: ImageVector
    get() {
        if (_ShiftsAvailability20 != null) {
            return _ShiftsAvailability20!!
        }
        _ShiftsAvailability20 = ImageVector.Builder(
            name = "ShiftsAvailability20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.92f, 6.08f)
                arcToRelative(5f, 5f, 0f, true, false, -5.84f, 5.84f)
                curveToRelative(-0.05f, 0.32f, -0.08f, 0.66f, -0.08f, 1f)
                arcTo(6f, 6f, 0f, true, true, 12.92f, 6f)
                curveToRelative(-0.34f, 0f, -0.68f, 0.03f, -1f, 0.08f)
                close()
                moveToRelative(-0.57f, 4.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(12.29f, 13f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(13f, 13.71f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(13.71f, 13f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(13f, 12.29f)
                lineToRelative(-1.65f, -1.64f)
                close()
                moveTo(13f, 19f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveTo(9.35f, 5.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(6f, 7.29f)
                lineTo(4.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                close()
            }
        }.build()
        return _ShiftsAvailability20!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsAvailability20: ImageVector? = null
