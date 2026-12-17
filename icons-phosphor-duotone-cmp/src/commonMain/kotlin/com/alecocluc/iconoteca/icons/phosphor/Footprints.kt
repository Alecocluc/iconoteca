package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Footprints: ImageVector
    get() {
        if (_Footprints != null) {
            return _Footprints!!
        }
        _Footprints = ImageVector.Builder(
            name = "Footprints",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 192f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                close()
                moveTo(48f, 180f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                verticalLineTo(168f)
                horizontalLineTo(48f)
                close()
                moveTo(76f, 24f)
                curveToRelative(-24.52f, 0f, -51.46f, 80f, -25.26f, 112f)
                horizontalLineToRelative(50.52f)
                curveTo(127.46f, 104f, 100.52f, 24f, 76f, 24f)
                close()
                moveTo(205.26f, 160f)
                curveToRelative(26.2f, -32f, -0.74f, -112f, -25.26f, -112f)
                reflectiveCurveToRelative(-51.46f, 80f, -25.26f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.06f, 184f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(36f, 36f, 0f, false, false, 72.05f, 0f)
                verticalLineTo(192f)
                arcTo(8f, 8f, 0f, false, false, 208.06f, 184f)
                close()
                moveToRelative(-8f, 20f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(40f)
                close()
                moveTo(104f, 160f)
                horizontalLineToRelative(-56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(12f)
                arcTo(36f, 36f, 0f, false, false, 112f, 180f)
                verticalLineTo(168f)
                arcTo(8f, 8f, 0f, false, false, 104f, 160f)
                close()
                moveToRelative(-8f, 20f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(96f)
                close()
                moveTo(76f, 16f)
                curveTo(64.36f, 16f, 53.07f, 26.31f, 44.2f, 45f)
                curveToRelative(-13.93f, 29.38f, -18.56f, 73f, 0.29f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 6.2f, 2.93f)
                horizontalLineToRelative(50.55f)
                arcToRelative(8f, 8f, 0f, false, false, 6.2f, -2.93f)
                curveToRelative(18.85f, -23f, 14.22f, -66.65f, 0.29f, -96f)
                curveTo(98.85f, 26.31f, 87.57f, 16f, 76f, 16f)
                close()
                moveTo(97.15f, 128f)
                horizontalLineTo(54.78f)
                curveToRelative(-11.4f, -18.1f, -7.21f, -52.7f, 3.89f, -76.11f)
                curveTo(65.14f, 38.22f, 72.17f, 32f, 76f, 32f)
                reflectiveCurveToRelative(10.82f, 6.22f, 17.3f, 19.89f)
                curveTo(104.36f, 75.3f, 108.55f, 109.9f, 97.15f, 128f)
                close()
                moveToRelative(57.61f, 40f)
                horizontalLineToRelative(50.55f)
                arcToRelative(8f, 8f, 0f, false, false, 6.2f, -2.93f)
                curveToRelative(18.85f, -23f, 14.22f, -66.65f, 0.29f, -96f)
                curveTo(202.93f, 50.31f, 191.64f, 40f, 180f, 40f)
                reflectiveCurveToRelative(-22.89f, 10.31f, -31.77f, 29f)
                curveToRelative(-13.93f, 29.38f, -18.56f, 73f, 0.29f, 96f)
                arcTo(8f, 8f, 0f, false, false, 154.76f, 168f)
                close()
                moveToRelative(8f, -92.11f)
                curveTo(169.22f, 62.22f, 176.25f, 56f, 180f, 56f)
                reflectiveCurveToRelative(10.81f, 6.22f, 17.29f, 19.89f)
                curveToRelative(11.1f, 23.41f, 15.29f, 58f, 3.89f, 76.11f)
                horizontalLineTo(158.85f)
                curveTo(147.45f, 133.9f, 151.64f, 99.3f, 162.74f, 75.89f)
                close()
            }
        }.build()
        return _Footprints!!
    }

@Suppress("ObjectPropertyName")
private var _Footprints: ImageVector? = null
