package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaperPlaneTilt: ImageVector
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
                moveTo(230.14f, 25.86f)
                arcToRelative(20f, 20f, 0f, false, false, -19.57f, -5.11f)
                lineToRelative(-0.22f, 0.07f)
                lineTo(18.44f, 79f)
                arcToRelative(20f, 20f, 0f, false, false, -3f, 37.28f)
                lineToRelative(84.32f, 40f)
                lineToRelative(40f, 84.32f)
                arcToRelative(19.81f, 19.81f, 0f, false, false, 18f, 11.44f)
                curveToRelative(0.57f, 0f, 1.15f, 0f, 1.73f, -0.07f)
                arcTo(19.82f, 19.82f, 0f, false, false, 177f, 237.56f)
                lineTo(235.18f, 45.65f)
                arcToRelative(1.42f, 1.42f, 0f, false, false, 0.07f, -0.22f)
                arcTo(20f, 20f, 0f, false, false, 230.14f, 25.86f)
                close()
                moveTo(157f, 220.92f)
                lineToRelative(-33.72f, -71.19f)
                lineToRelative(45.25f, -45.25f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-45.25f, 45.25f)
                lineTo(35.08f, 99f)
                lineTo(210f, 46f)
                close()
            }
        }.build()
        return _PaperPlaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneTilt: ImageVector? = null
