package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WavingHand: ImageVector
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
                moveToRelative(7.9f, -3.57f)
                lineTo(3.42f, 8.91f)
                curveTo(0.2f, 12.13f, 0.2f, 17.35f, 3.42f, 20.58f)
                reflectiveCurveToRelative(8.44f, 3.22f, 11.67f, 0f)
                lineToRelative(7.95f, -7.95f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(-5.3f, 5.3f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(7.42f, -7.42f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(-6.72f, 6.72f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(7.78f, -7.78f)
                lineToRelative(-1.76f, -1.76f)
                lineToRelative(-7.78f, 7.78f)
                lineToRelative(-0.7f, -0.71f)
                lineToRelative(6.36f, -6.36f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(-8.51f, 8.51f)
                arcToRelative(4.003f, 4.003f, 0f, false, true, -0.33f, 5.28f)
                lineToRelative(-0.71f, -0.71f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineToRelative(-0.35f, -0.35f)
                lineToRelative(4.95f, -4.95f)
                lineTo(8.9f, 3.43f)
                close()
            }
        }.build()
        return _WavingHand!!
    }

@Suppress("ObjectPropertyName")
private var _WavingHand: ImageVector? = null
