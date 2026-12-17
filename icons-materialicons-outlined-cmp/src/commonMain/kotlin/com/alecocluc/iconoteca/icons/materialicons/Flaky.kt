package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Flaky: ImageVector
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
                moveToRelative(14.05f, 17.58f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-2.4f, -2.4f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(1.35f, 1.35f)
                lineTo(16.54f, 13f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(-3.54f, 3.54f)
                lineToRelative(-0.01f, -0.02f)
                close()
                moveTo(12f, 2f)
                curveTo(6.5f, 2f, 2f, 6.5f, 2f, 12f)
                reflectiveCurveToRelative(4.5f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.5f, 10f, -10f)
                reflectiveCurveTo(17.5f, 2f, 12f, 2f)
                close()
                moveTo(7.34f, 6.28f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-1.06f, -1.06f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(1.06f, -1.06f)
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
