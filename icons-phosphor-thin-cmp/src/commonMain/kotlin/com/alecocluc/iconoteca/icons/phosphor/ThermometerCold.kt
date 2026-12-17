package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ThermometerCold: ImageVector
    get() {
        if (_ThermometerCold != null) {
            return _ThermometerCold!!
        }
        _ThermometerCold = ImageVector.Builder(
            name = "ThermometerCold",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.67f, 73.92f)
                lineToRelative(-25.2f, 8.18f)
                lineTo(238f, 103.54f)
                arcToRelative(4f, 4f, 0f, true, true, -6.47f, 4.7f)
                lineTo(216f, 86.81f)
                lineToRelative(-15.57f, 21.43f)
                arcToRelative(4f, 4f, 0f, false, true, -3.24f, 1.65f)
                arcToRelative(4f, 4f, 0f, false, true, -3.23f, -6.35f)
                lineTo(209.53f, 82.1f)
                lineToRelative(-25.2f, -8.18f)
                arcToRelative(4f, 4f, 0f, true, true, 2.47f, -7.61f)
                lineTo(212f, 74.49f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(74.49f)
                lineToRelative(25.2f, -8.18f)
                arcToRelative(4f, 4f, 0f, true, true, 2.47f, 7.61f)
                close()
                moveTo(148f, 184f)
                arcToRelative(28f, 28f, 0f, true, true, -32f, -27.71f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(36.29f)
                arcTo(28f, 28f, 0f, false, true, 148f, 184f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, 20f)
                arcTo(20f, 20f, 0f, false, false, 140f, 184f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(60f, 60f, 0f, true, true, -96f, -48f)
                verticalLineTo(48f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(88f)
                arcTo(60.06f, 60.06f, 0f, false, true, 180f, 184f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, -22.29f, -42.68f)
                arcTo(4f, 4f, 0f, false, true, 148f, 138f)
                verticalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(4f, 4f, 0f, false, true, -1.71f, 3.28f)
                arcTo(52f, 52f, 0f, true, false, 172f, 184f)
                close()
            }
        }.build()
        return _ThermometerCold!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerCold: ImageVector? = null
