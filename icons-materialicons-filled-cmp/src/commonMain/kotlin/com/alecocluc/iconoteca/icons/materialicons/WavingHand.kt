package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.WavingHand: ImageVector
    get() {
        if (_WavingHand != null) {
            return _WavingHand!!
        }
        _WavingHand = ImageVector.Builder(
            name = "WavingHand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 17f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                verticalLineToRelative(-1.5f)
                curveToRelative(2.48f, 0f, 4.5f, -2.02f, 4.5f, -4.5f)
                horizontalLineTo(23f)
                close()
                moveTo(1f, 7f)
                curveToRelative(0f, -3.31f, 2.69f, -6f, 6f, -6f)
                verticalLineToRelative(1.5f)
                curveTo(4.52f, 2.5f, 2.5f, 4.52f, 2.5f, 7f)
                horizontalLineTo(1f)
                close()
                moveToRelative(7.01f, -2.68f)
                lineToRelative(-4.6f, 4.6f)
                curveToRelative(-3.22f, 3.22f, -3.22f, 8.45f, 0f, 11.67f)
                reflectiveCurveToRelative(8.45f, 3.22f, 11.67f, 0f)
                lineToRelative(7.07f, -7.07f)
                curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0f, -1.77f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 0f)
                lineToRelative(-4.42f, 4.42f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(6.54f, -6.54f)
                curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0f, -1.77f)
                reflectiveCurveToRelative(-1.28f, -0.49f, -1.77f, 0f)
                lineToRelative(-5.83f, 5.83f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(6.89f, -6.89f)
                curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0f, -1.77f)
                reflectiveCurveToRelative(-1.28f, -0.49f, -1.77f, 0f)
                lineToRelative(-6.89f, 6.89f)
                lineToRelative(-0.69f, -0.7f)
                lineToRelative(5.48f, -5.48f)
                curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0f, -1.77f)
                reflectiveCurveToRelative(-1.28f, -0.49f, -1.77f, 0f)
                lineToRelative(-7.62f, 7.62f)
                arcToRelative(4.003f, 4.003f, 0f, false, true, -0.33f, 5.28f)
                lineToRelative(-0.71f, -0.71f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineToRelative(-0.35f, -0.35f)
                lineToRelative(4.07f, -4.07f)
                curveToRelative(0.49f, -0.49f, 0.49f, -1.28f, 0f, -1.77f)
                arcToRelative(1.27f, 1.27f, 0f, false, false, -1.78f, 0.01f)
                close()
            }
        }.build()
        return _WavingHand!!
    }

@Suppress("ObjectPropertyName")
private var _WavingHand: ImageVector? = null
