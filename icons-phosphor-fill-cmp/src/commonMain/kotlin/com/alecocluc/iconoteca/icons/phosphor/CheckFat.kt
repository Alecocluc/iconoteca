package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CheckFat: ImageVector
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
            ) {
                moveTo(243.33f, 90.91f)
                lineTo(114.92f, 219.31f)
                arcToRelative(16f, 16f, 0f, false, true, -22.63f, 0f)
                lineToRelative(-71.62f, -72f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.61f)
                lineToRelative(24f, -24f)
                arcToRelative(16f, 16f, 0f, false, true, 22.57f, -0.06f)
                lineToRelative(36.64f, 35.27f)
                lineToRelative(0.11f, 0.11f)
                horizontalLineToRelative(0f)
                lineToRelative(92.73f, -91.37f)
                arcToRelative(16f, 16f, 0f, false, true, 22.58f, 0f)
                lineToRelative(24f, 23.56f)
                arcTo(16f, 16f, 0f, false, true, 243.33f, 90.91f)
                close()
            }
        }.build()
        return _CheckFat!!
    }

@Suppress("ObjectPropertyName")
private var _CheckFat: ImageVector? = null
