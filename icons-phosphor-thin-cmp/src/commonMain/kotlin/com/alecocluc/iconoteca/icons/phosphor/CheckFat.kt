package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CheckFat: ImageVector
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
                moveTo(240.47f, 71.09f)
                lineToRelative(-24f, -23.58f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-92.71f, 91.34f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(0f, -0.06f)
                lineTo(64.48f, 103.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(71.61f, 72f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineTo(240.49f, 88.08f)
                arcTo(12f, 12f, 0f, false, false, 240.47f, 71.09f)
                close()
                moveToRelative(-5.63f, 11.34f)
                lineTo(106.43f, 210.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.65f, 0f)
                lineToRelative(-71.61f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(24f, -24f)
                arcTo(4f, 4f, 0f, false, true, 56f, 108f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, 2.9f, 1.21f)
                lineToRelative(36.66f, 35.29f)
                arcToRelative(12f, 12f, 0f, false, false, 16.93f, 0f)
                lineToRelative(92.71f, -91.33f)
                arcToRelative(4f, 4f, 0f, false, true, 5.68f, 0f)
                lineToRelative(24f, 23.58f)
                arcTo(4f, 4f, 0f, false, true, 234.84f, 82.43f)
                close()
            }
        }.build()
        return _CheckFat!!
    }

@Suppress("ObjectPropertyName")
private var _CheckFat: ImageVector? = null
