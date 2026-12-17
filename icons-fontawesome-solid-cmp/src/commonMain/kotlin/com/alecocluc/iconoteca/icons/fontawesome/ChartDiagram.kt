package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChartDiagram: ImageVector
    get() {
        if (_ChartDiagram != null) {
            return _ChartDiagram!!
        }
        _ChartDiagram = ImageVector.Builder(
            name = "ChartDiagram",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 32f)
                curveTo(53.5f, 32f, 32f, 53.5f, 32f, 80f)
                reflectiveCurveToRelative(21.5f, 48f, 48f, 48f)
                lineToRelative(152f, 0f)
                lineToRelative(0f, 40f)
                lineToRelative(-48f, 48f)
                lineToRelative(-72f, 0f)
                curveToRelative(-39.8f, 0f, -72f, 32.2f, -72f, 72f)
                lineToRelative(0f, 64f)
                lineToRelative(-8f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(72f, 0f)
                lineToRelative(48f, 48f)
                lineToRelative(0f, 40f)
                lineToRelative(-8f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -40f)
                lineToRelative(48f, -48f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 64f)
                lineToRelative(-8f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -39.8f, -32.2f, -72f, -72f, -72f)
                lineToRelative(-72f, 0f)
                lineToRelative(-48f, -48f)
                lineToRelative(0f, -40f)
                lineToRelative(152f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                lineTo(80f, 32f)
                close()
            }
        }.build()
        return _ChartDiagram!!
    }

@Suppress("ObjectPropertyName")
private var _ChartDiagram: ImageVector? = null
