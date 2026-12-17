package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CheckFat: ImageVector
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
                moveTo(241.87f, 69.66f)
                lineToRelative(-24f, -23.56f)
                arcToRelative(14f, 14f, 0f, false, false, -19.77f, 0f)
                lineToRelative(-92.72f, 91.34f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-0.09f, -0.08f)
                lineTo(65.85f, 102.05f)
                arcToRelative(14f, 14f, 0f, false, false, -19.75f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.79f)
                lineToRelative(71.62f, 72f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineTo(241.91f, 89.5f)
                arcTo(14f, 14f, 0f, false, false, 241.87f, 69.66f)
                close()
                moveTo(233.42f, 81f)
                lineTo(105f, 209.41f)
                arcToRelative(2f, 2f, 0f, false, true, -2.81f, 0f)
                lineToRelative(-71.62f, -72f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineToRelative(24f, -24f)
                arcTo(2f, 2f, 0f, false, true, 56f, 110f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.58f)
                lineToRelative(0.08f, 0.08f)
                lineToRelative(36.66f, 35.28f)
                arcToRelative(14f, 14f, 0f, false, false, 19.72f, 0f)
                lineToRelative(92.72f, -91.35f)
                arcToRelative(2f, 2f, 0f, false, true, 2.87f, 0f)
                lineToRelative(24f, 23.56f)
                arcTo(2f, 2f, 0f, false, true, 233.42f, 81f)
                close()
            }
        }.build()
        return _CheckFat!!
    }

@Suppress("ObjectPropertyName")
private var _CheckFat: ImageVector? = null
