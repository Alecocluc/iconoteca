package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Insights: ImageVector
    get() {
        if (_Insights != null) {
            return _Insights!!
        }
        _Insights = ImageVector.Builder(
            name = "Insights",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8f)
                curveToRelative(-1.45f, 0f, -2.26f, 1.44f, -1.93f, 2.51f)
                lineToRelative(-3.55f, 3.56f)
                curveToRelative(-0.3f, -0.09f, -0.74f, -0.09f, -1.04f, 0f)
                lineToRelative(-2.55f, -2.55f)
                curveTo(12.27f, 10.45f, 11.46f, 9f, 10f, 9f)
                curveToRelative(-1.45f, 0f, -2.27f, 1.44f, -1.93f, 2.52f)
                lineToRelative(-4.56f, 4.55f)
                curveTo(2.44f, 15.74f, 1f, 16.55f, 1f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                curveToRelative(1.45f, 0f, 2.26f, -1.44f, 1.93f, -2.51f)
                lineToRelative(4.55f, -4.56f)
                curveToRelative(0.3f, 0.09f, 0.74f, 0.09f, 1.04f, 0f)
                lineToRelative(2.55f, 2.55f)
                curveTo(12.73f, 16.55f, 13.54f, 18f, 15f, 18f)
                curveToRelative(1.45f, 0f, 2.27f, -1.44f, 1.93f, -2.52f)
                lineToRelative(3.56f, -3.55f)
                curveToRelative(1.07f, 0.33f, 2.51f, -0.48f, 2.51f, -1.93f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 9f)
                lineToRelative(0.94f, -2.07f)
                lineTo(18f, 6f)
                lineToRelative(-2.06f, -0.93f)
                lineTo(15f, 3f)
                lineToRelative(-0.92f, 2.07f)
                lineTo(12f, 6f)
                lineToRelative(2.08f, 0.93f)
                close()
                moveTo(3.5f, 11f)
                lineTo(4f, 9f)
                lineToRelative(2f, -0.5f)
                lineTo(4f, 8f)
                lineToRelative(-0.5f, -2f)
                lineTo(3f, 8f)
                lineToRelative(-2f, 0.5f)
                lineTo(3f, 9f)
                close()
            }
        }.build()
        return _Insights!!
    }

@Suppress("ObjectPropertyName")
private var _Insights: ImageVector? = null
