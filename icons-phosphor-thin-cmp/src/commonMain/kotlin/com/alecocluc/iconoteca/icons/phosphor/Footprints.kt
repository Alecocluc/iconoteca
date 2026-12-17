package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Footprints: ImageVector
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
            ) {
                moveTo(208f, 188f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(12f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                verticalLineTo(192f)
                arcTo(4f, 4f, 0f, false, false, 208f, 188f)
                close()
                moveToRelative(-4f, 16f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(48f)
                close()
                moveTo(104f, 164f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(12f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                verticalLineTo(168f)
                arcTo(4f, 4f, 0f, false, false, 104f, 164f)
                close()
                moveToRelative(-4f, 16f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(48f)
                close()
                moveTo(76f, 20f)
                curveToRelative(-9.82f, 0f, -20.07f, 9.75f, -28.12f, 26.75f)
                curveToRelative(-13.39f, 28.27f, -18f, 70.05f, -0.23f, 91.78f)
                arcToRelative(4f, 4f, 0f, false, false, 3.1f, 1.47f)
                horizontalLineToRelative(50.51f)
                arcToRelative(4f, 4f, 0f, false, false, 3.1f, -1.47f)
                curveToRelative(17.79f, -21.73f, 13.16f, -63.51f, -0.23f, -91.78f)
                curveTo(96.08f, 29.75f, 85.83f, 20f, 76f, 20f)
                close()
                moveTo(99.3f, 132f)
                horizontalLineTo(52.71f)
                curveToRelative(-13.8f, -19f, -9.79f, -56.08f, 2.4f, -81.82f)
                curveTo(61.59f, 36.5f, 69.59f, 28f, 76f, 28f)
                reflectiveCurveToRelative(14.42f, 8.5f, 20.9f, 22.18f)
                curveTo(109.09f, 75.92f, 113.1f, 113f, 99.3f, 132f)
                close()
                moveToRelative(55.44f, 32f)
                horizontalLineToRelative(50.51f)
                arcToRelative(4f, 4f, 0f, false, false, 3.1f, -1.47f)
                curveToRelative(17.79f, -21.73f, 13.16f, -63.51f, -0.23f, -91.78f)
                curveTo(200.07f, 53.75f, 189.82f, 44f, 180f, 44f)
                reflectiveCurveToRelative(-20.08f, 9.75f, -28.13f, 26.75f)
                curveToRelative(-13.39f, 28.27f, -18f, 70.05f, -0.23f, 91.78f)
                arcTo(4f, 4f, 0f, false, false, 154.74f, 164f)
                close()
                moveToRelative(4.36f, -89.82f)
                curveTo(165.58f, 60.5f, 173.58f, 52f, 180f, 52f)
                reflectiveCurveToRelative(14.41f, 8.5f, 20.89f, 22.18f)
                curveToRelative(12.19f, 25.74f, 16.2f, 62.82f, 2.4f, 81.82f)
                horizontalLineTo(156.7f)
                curveTo(142.9f, 137f, 146.91f, 99.92f, 159.1f, 74.18f)
                close()
            }
        }.build()
        return _Footprints!!
    }

@Suppress("ObjectPropertyName")
private var _Footprints: ImageVector? = null
