package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaperPlaneTilt: ImageVector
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
                moveTo(225.88f, 30.12f)
                arcToRelative(13.83f, 13.83f, 0f, false, false, -13.7f, -3.58f)
                lineToRelative(-0.11f, 0f)
                lineTo(20.14f, 84.77f)
                arcTo(14f, 14f, 0f, false, false, 18f, 110.88f)
                lineToRelative(85.61f, 40.55f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, 0.95f, 0.95f)
                lineTo(145.12f, 238f)
                arcToRelative(13.87f, 13.87f, 0f, false, false, 12.61f, 8f)
                curveToRelative(0.4f, 0f, 0.81f, 0f, 1.21f, -0.05f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 12.29f, -10.09f)
                lineToRelative(58.2f, -191.93f)
                lineToRelative(0f, -0.11f)
                arcTo(13.83f, 13.83f, 0f, false, false, 225.88f, 30.12f)
                close()
                moveToRelative(-8f, 10.4f)
                lineTo(159.73f, 232.43f)
                lineToRelative(0f, 0.11f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, -1.76f, 1.45f)
                arcToRelative(1.86f, 1.86f, 0f, false, true, -2f, -1.14f)
                lineToRelative(-40f, -84.36f)
                lineToRelative(48.24f, -48.24f)
                arcToRelative(6f, 6f, 0f, true, false, -8.49f, -8.49f)
                lineTo(107.52f, 140f)
                lineTo(23.15f, 100f)
                arcToRelative(2f, 2f, 0f, false, true, 0.31f, -3.74f)
                lineToRelative(0.11f, 0f)
                lineTo(215.48f, 38.08f)
                arcToRelative(1.94f, 1.94f, 0f, false, true, 1.92f, 0.52f)
                arcTo(2f, 2f, 0f, false, true, 217.92f, 40.52f)
                close()
            }
        }.build()
        return _PaperPlaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneTilt: ImageVector? = null
