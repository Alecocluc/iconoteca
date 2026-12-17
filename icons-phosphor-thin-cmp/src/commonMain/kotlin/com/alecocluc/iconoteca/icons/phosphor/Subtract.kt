package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Subtract: ImageVector
    get() {
        if (_Subtract != null) {
            return _Subtract!!
        }
        _Subtract = ImageVector.Builder(
            name = "Subtract",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171.17f, 84.82f)
                arcToRelative(76f, 76f, 0f, true, false, -86.35f, 86.35f)
                arcToRelative(76f, 76f, 0f, true, false, 86.35f, -86.35f)
                close()
                moveTo(228f, 160f)
                arcToRelative(68.63f, 68.63f, 0f, false, true, -1.27f, 13.07f)
                lineToRelative(-57.34f, -57.34f)
                arcTo(76f, 76f, 0f, false, false, 172f, 96f)
                curveToRelative(0f, -1f, 0f, -2f, -0.07f, -2.94f)
                arcTo(67.79f, 67.79f, 0f, false, true, 228f, 160f)
                close()
                moveToRelative(-81.19f, -7.54f)
                lineToRelative(58.33f, 58.34f)
                arcTo(68.14f, 68.14f, 0f, false, true, 182f, 224.33f)
                lineToRelative(-57.78f, -57.78f)
                arcTo(76.35f, 76.35f, 0f, false, false, 146.81f, 152.46f)
                close()
                moveToRelative(5.65f, -5.65f)
                arcToRelative(76.35f, 76.35f, 0f, false, false, 14.09f, -22.6f)
                lineTo(224.33f, 182f)
                arcToRelative(68.14f, 68.14f, 0f, false, true, -13.53f, 23.15f)
                close()
                moveTo(28f, 96f)
                arcToRelative(68f, 68f, 0f, true, true, 68f, 68f)
                arcTo(68.07f, 68.07f, 0f, false, true, 28f, 96f)
                close()
                moveToRelative(65.06f, 75.93f)
                curveToRelative(1f, 0f, 2f, 0.07f, 2.94f, 0.07f)
                arcToRelative(76f, 76f, 0f, false, false, 19.73f, -2.61f)
                lineToRelative(57.34f, 57.34f)
                arcTo(68.63f, 68.63f, 0f, false, true, 160f, 228f)
                arcTo(67.79f, 67.79f, 0f, false, true, 93.06f, 171.93f)
                close()
            }
        }.build()
        return _Subtract!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract: ImageVector? = null
