package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CheckFat: ImageVector
    get() {
        if (_CheckFat != null) {
            return _CheckFat!!
        }
        _CheckFat = ImageVector.Builder(
            name = "CheckFat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(237.66f, 85.26f)
                lineToRelative(-128.4f, 128.4f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-71.6f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.31f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(36.68f, 35.32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(92.68f, -91.32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(24f, 23.6f)
                arcTo(8f, 8f, 0f, false, true, 237.66f, 85.26f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.28f, 68.24f)
                lineToRelative(-24f, -23.56f)
                arcToRelative(16f, 16f, 0f, false, false, -22.58f, 0f)
                lineTo(104f, 136f)
                horizontalLineToRelative(0f)
                lineToRelative(-0.11f, -0.11f)
                lineTo(67.25f, 100.62f)
                arcToRelative(16f, 16f, 0f, false, false, -22.57f, 0.06f)
                lineToRelative(-24f, 24f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.61f)
                lineToRelative(71.62f, 72f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineTo(243.33f, 90.91f)
                arcTo(16f, 16f, 0f, false, false, 243.28f, 68.24f)
                close()
                moveTo(103.62f, 208f)
                lineTo(32f, 136f)
                lineToRelative(24f, -24f)
                lineToRelative(0.11f, 0.11f)
                lineToRelative(36.64f, 35.27f)
                arcToRelative(16f, 16f, 0f, false, false, 22.52f, 0f)
                lineTo(208.06f, 56f)
                lineTo(232f, 79.6f)
                close()
            }
        }.build()
        return _CheckFat!!
    }

@Suppress("ObjectPropertyName")
private var _CheckFat: ImageVector? = null
