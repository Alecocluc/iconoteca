package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BaseballCap: ImageVector
    get() {
        if (_BaseballCap != null) {
            return _BaseballCap!!
        }
        _BaseballCap = ImageVector.Builder(
            name = "BaseballCap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 152f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, true, -25.48f, 12.88f)
                curveTo(182.53f, 185.26f, 159f, 176f, 128f, 176f)
                reflectiveCurveToRelative(-54.53f, 9.26f, -70.52f, 20.88f)
                arcTo(16f, 16f, 0f, false, true, 32f, 184f)
                verticalLineTo(152f)
                arcToRelative(160f, 160f, 0f, false, true, 192f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104.12f, 104.12f, 0f, false, false, 24f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                arcToRelative(24.11f, 24.11f, 0f, false, false, 14.18f, -4.64f)
                curveTo(74.33f, 194.53f, 95.6f, 184f, 128f, 184f)
                reflectiveCurveToRelative(53.67f, 10.52f, 65.81f, 19.35f)
                arcTo(24f, 24f, 0f, false, false, 232f, 184f)
                verticalLineTo(128f)
                arcTo(104.12f, 104.12f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(88f, 104f)
                verticalLineToRelative(8.87f)
                arcToRelative(166f, 166f, 0f, false, false, -40.94f, -18.22f)
                arcTo(167f, 167f, 0f, false, false, 146.19f, 41.9f)
                arcTo(88.15f, 88.15f, 0f, false, true, 216f, 128f)
                close()
                moveTo(128f, 44.27f)
                arcToRelative(152.47f, 152.47f, 0f, false, true, 30.4f, 70.46f)
                arcToRelative(170.85f, 170.85f, 0f, false, false, -60.84f, 0f)
                arcTo(153.31f, 153.31f, 0f, false, true, 128f, 44.27f)
                close()
                moveTo(109.81f, 41.9f)
                arcToRelative(167f, 167f, 0f, false, false, -28.87f, 76.76f)
                arcTo(166f, 166f, 0f, false, false, 40f, 136.88f)
                verticalLineTo(128f)
                arcTo(88.15f, 88.15f, 0f, false, true, 109.81f, 41.9f)
                close()
                moveTo(211.66f, 191.11f)
                arcToRelative(8f, 8f, 0f, false, true, -8.44f, -0.69f)
                curveTo(189.16f, 180.2f, 164.7f, 168f, 128f, 168f)
                reflectiveCurveTo(66.84f, 180.2f, 52.78f, 190.42f)
                arcToRelative(8f, 8f, 0f, false, true, -8.44f, 0.69f)
                arcTo(7.77f, 7.77f, 0f, false, true, 40f, 184f)
                verticalLineTo(156.07f)
                arcToRelative(152f, 152f, 0f, false, true, 176f, 0f)
                verticalLineTo(184f)
                arcTo(7.77f, 7.77f, 0f, false, true, 211.66f, 191.11f)
                close()
            }
        }.build()
        return _BaseballCap!!
    }

@Suppress("ObjectPropertyName")
private var _BaseballCap: ImageVector? = null
