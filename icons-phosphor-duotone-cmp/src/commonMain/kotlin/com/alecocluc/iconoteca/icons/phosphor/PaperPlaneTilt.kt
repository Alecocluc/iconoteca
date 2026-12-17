package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaperPlaneTilt: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(223.69f, 42.18f)
                lineToRelative(-58.22f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -14.92f, 1.25f)
                lineTo(110f, 149.81f)
                arcToRelative(8f, 8f, 0f, false, false, -3.8f, -3.8f)
                lineTo(20.58f, 105.45f)
                arcToRelative(8f, 8f, 0f, false, true, 1.25f, -14.92f)
                lineToRelative(192f, -58.22f)
                arcTo(8f, 8f, 0f, false, true, 223.69f, 42.18f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.32f, 28.68f)
                arcToRelative(16f, 16f, 0f, false, false, -15.66f, -4.08f)
                lineToRelative(-0.15f, 0f)
                lineTo(19.57f, 82.84f)
                arcToRelative(16f, 16f, 0f, false, false, -2.42f, 29.84f)
                lineToRelative(85.62f, 40.55f)
                lineToRelative(40.55f, 85.62f)
                arcTo(15.86f, 15.86f, 0f, false, false, 157.74f, 248f)
                quadToRelative(0.69f, 0f, 1.38f, -0.06f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 14f, -11.51f)
                lineToRelative(58.2f, -191.94f)
                curveToRelative(0f, -0.05f, 0f, -0.1f, 0f, -0.15f)
                arcTo(16f, 16f, 0f, false, false, 227.32f, 28.68f)
                close()
                moveTo(157.83f, 231.85f)
                lineToRelative(-0.05f, 0.14f)
                lineTo(118.42f, 148.9f)
                lineToRelative(47.24f, -47.25f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, -11.31f)
                lineTo(107.1f, 137.58f)
                lineTo(24f, 98.22f)
                lineToRelative(0.14f, 0f)
                lineTo(216f, 40f)
                close()
            }
        }.build()
        return _PaperPlaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneTilt: ImageVector? = null
