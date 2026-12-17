package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BatchPrediction: ImageVector
    get() {
        if (_BatchPrediction != null) {
            return _BatchPrediction!!
        }
        _BatchPrediction = ImageVector.Builder(
            name = "BatchPrediction",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 8f)
                horizontalLineTo(5f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(14f)
                verticalLineTo(8f)
                close()
                moveToRelative(-6f, 12.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, -2.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, -1.5f, -2.5f, -3f, -2.5f, -5f)
                curveToRelative(0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                curveToRelative(0f, 2f, -2.5f, 3.5f, -2.5f, 5f)
                close()
                moveToRelative(5f, -11.5f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-1f, -3f)
                horizontalLineTo(7f)
                verticalLineTo(2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _BatchPrediction!!
    }

@Suppress("ObjectPropertyName")
private var _BatchPrediction: ImageVector? = null
