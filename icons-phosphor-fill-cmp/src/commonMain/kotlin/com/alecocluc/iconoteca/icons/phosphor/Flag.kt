package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, -2.76f, 6f)
                curveToRelative(-15.28f, 13.23f, -29.89f, 18f, -43.82f, 18f)
                curveToRelative(-18.91f, 0f, -36.57f, -8.74f, -53f, -16.85f)
                curveTo(97.87f, 162f, 74.79f, 150.61f, 48f, 171.77f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 2.77f, -6f)
                horizontalLineToRelative(0f)
                curveToRelative(36f, -31.18f, 68.31f, -15.21f, 96.79f, -1.12f)
                curveTo(159f, 54.46f, 182.79f, 66.2f, 210.76f, 42f)
                arcTo(8f, 8f, 0f, false, true, 224f, 48f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
