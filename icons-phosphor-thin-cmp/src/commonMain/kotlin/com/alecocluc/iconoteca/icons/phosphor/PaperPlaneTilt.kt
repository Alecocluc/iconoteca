package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaperPlaneTilt: ImageVector
    get() {
        if (_PaperPlaneTilt != null) {
            return _PaperPlaneTilt!!
        }
        _PaperPlaneTilt = ImageVector.Builder(
            name = "PaperPlaneTilt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.47f, 31.52f)
                arcToRelative(11.87f, 11.87f, 0f, false, false, -11.82f, -3f)
                lineTo(20.74f, 86.67f)
                arcToRelative(12f, 12f, 0f, false, false, -1.88f, 22.4f)
                lineToRelative(85.61f, 40.55f)
                arcToRelative(4f, 4f, 0f, false, true, 1.91f, 1.9f)
                lineToRelative(40.55f, 85.62f)
                arcTo(11.88f, 11.88f, 0f, false, false, 157.74f, 244f)
                curveToRelative(0.34f, 0f, 0.69f, 0f, 1f, 0f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 10.52f, -8.63f)
                lineToRelative(58.21f, -192f)
                lineToRelative(0f, -0.08f)
                arcTo(11.85f, 11.85f, 0f, false, false, 224.47f, 31.52f)
                close()
                moveToRelative(-4.62f, 9.54f)
                lineToRelative(-58.23f, 192f)
                arcToRelative(4f, 4f, 0f, false, true, -7.46f, 0.63f)
                lineTo(113.61f, 148.1f)
                arcToRelative(0.05f, 0.05f, 0f, false, true, 0f, 0f)
                lineToRelative(49.24f, -49.23f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineToRelative(-49.24f, 49.24f)
                lineToRelative(0f, 0f)
                lineTo(22.29f, 101.84f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, -2.27f, -4f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 3f, -3.54f)
                lineTo(214.9f, 36.16f)
                arcTo(3.93f, 3.93f, 0f, false, true, 216f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, 2.79f, 1.19f)
                arcTo(3.93f, 3.93f, 0f, false, true, 219.85f, 41.06f)
                close()
            }
        }.build()
        return _PaperPlaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneTilt: ImageVector? = null
