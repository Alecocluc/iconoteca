package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Flaky: ImageVector
    get() {
        if (_Flaky != null) {
            return _Flaky!!
        }
        _Flaky = ImageVector.Builder(
            name = "Flaky",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.16f, 15.72f)
                arcToRelative(0.754f, 0.754f, 0f, false, true, 0f, -1.06f)
                curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                lineToRelative(0.82f, 0.82f)
                lineTo(16f, 13.52f)
                curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.65f, 2.65f)
                curveToRelative(-0.19f, 0.19f, -0.51f, 0.2f, -0.7f, 0f)
                lineToRelative(-1.55f, -1.51f)
                close()
                moveTo(12f, 2f)
                curveTo(6.5f, 2f, 2f, 6.5f, 2f, 12f)
                reflectiveCurveToRelative(4.5f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.5f, 10f, -10f)
                reflectiveCurveTo(17.5f, 2f, 12f, 2f)
                close()
                moveTo(7.87f, 6.81f)
                lineToRelative(0.88f, 0.88f)
                lineToRelative(0.88f, -0.88f)
                curveToRelative(0.29f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(-0.88f, 0.88f)
                lineToRelative(0.88f, 0.88f)
                curveToRelative(0.29f, 0.29f, 0.29f, 0.77f, 0f, 1.06f)
                curveToRelative(-0.29f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                lineToRelative(-0.88f, -0.88f)
                lineToRelative(-0.88f, 0.88f)
                curveToRelative(-0.29f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                arcToRelative(0.754f, 0.754f, 0f, false, true, 0f, -1.06f)
                lineToRelative(0.88f, -0.88f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.754f, 0.754f, 0f, false, true, 0f, -1.06f)
                curveToRelative(0.29f, -0.3f, 0.76f, -0.3f, 1.06f, 0f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-2.2f, 0f, -4.2f, -0.9f, -5.7f, -2.3f)
                lineTo(17.7f, 6.3f)
                curveTo(19.1f, 7.8f, 20f, 9.8f, 20f, 12f)
                curveToRelative(0f, 4.4f, -3.6f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _Flaky!!
    }

@Suppress("ObjectPropertyName")
private var _Flaky: ImageVector? = null
