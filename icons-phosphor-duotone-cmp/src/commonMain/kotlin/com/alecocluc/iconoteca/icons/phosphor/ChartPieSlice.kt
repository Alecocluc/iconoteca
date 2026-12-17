package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartPieSlice: ImageVector
    get() {
        if (_ChartPieSlice != null) {
            return _ChartPieSlice!!
        }
        _ChartPieSlice = ImageVector.Builder(
            name = "ChartPieSlice",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 37.5f)
                verticalLineToRelative(72f)
                lineToRelative(-62.4f, 36f)
                arcTo(96f, 96f, 0f, false, true, 96f, 37.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 116.43f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, -6.93f)
                verticalLineToRelative(-72f)
                arcTo(8f, 8f, 0f, false, false, 93.34f, 30f)
                arcTo(104.06f, 104.06f, 0f, false, false, 25.73f, 147f)
                arcToRelative(8f, 8f, 0f, false, false, 4.52f, 5.81f)
                arcToRelative(7.86f, 7.86f, 0f, false, false, 3.35f, 0.74f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, -1.07f)
                close()
                moveTo(88f, 49.62f)
                verticalLineToRelative(55.26f)
                lineTo(40.12f, 132.51f)
                curveTo(40f, 131f, 40f, 129.48f, 40f, 128f)
                arcTo(88.12f, 88.12f, 0f, false, true, 88f, 49.62f)
                close()
                moveToRelative(130.34f, 26.9f)
                curveToRelative(-0.09f, -0.18f, -0.18f, -0.37f, -0.29f, -0.55f)
                reflectiveCurveToRelative(-0.2f, -0.33f, -0.31f, -0.49f)
                arcTo(104.05f, 104.05f, 0f, false, false, 128f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(91.83f)
                lineToRelative(-78.81f, 45.9f)
                arcToRelative(8f, 8f, 0f, false, false, -2.87f, 11f)
                arcTo(104f, 104f, 0f, false, false, 232f, 128f)
                arcTo(103.34f, 103.34f, 0f, false, false, 218.34f, 76.52f)
                close()
                moveTo(136f, 40.36f)
                arcTo(88.05f, 88.05f, 0f, false, true, 199.89f, 77.3f)
                lineTo(136f, 114.51f)
                close()
                moveTo(128f, 216f)
                arcToRelative(88.45f, 88.45f, 0f, false, true, -71.49f, -36.68f)
                lineToRelative(75.4f, -43.91f)
                lineToRelative(0.22f, -0.14f)
                lineTo(207.9f, 91.14f)
                arcTo(88f, 88f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _ChartPieSlice!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPieSlice: ImageVector? = null
