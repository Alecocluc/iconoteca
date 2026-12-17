package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartLineDown: ImageVector
    get() {
        if (_ChartLineDown != null) {
            return _ChartLineDown!!
        }
        _ChartLineDown = ImageVector.Builder(
            name = "ChartLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(208f)
                horizontalLineTo(32f)
                verticalLineTo(48f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(60.69f)
                lineToRelative(56f, 56f)
                lineToRelative(26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(192f, 148.69f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 0.8f)
                curveToRelative(0f, 0.11f, 0f, 0.21f, -0.05f, 0.32f)
                reflectiveCurveToRelative(0f, 0.3f, -0.07f, 0.46f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, -0.09f, 0.37f)
                curveToRelative(0f, 0.13f, -0.06f, 0.26f, -0.1f, 0.39f)
                reflectiveCurveToRelative(-0.08f, 0.23f, -0.12f, 0.35f)
                lineToRelative(-0.14f, 0.39f)
                lineToRelative(-0.15f, 0.31f)
                curveToRelative(-0.06f, 0.13f, -0.12f, 0.27f, -0.19f, 0.4f)
                reflectiveCurveToRelative(-0.11f, 0.18f, -0.16f, 0.28f)
                lineToRelative(-0.24f, 0.39f)
                lineToRelative(-0.21f, 0.28f)
                lineToRelative(-0.26f, 0.35f)
                curveToRelative(-0.11f, 0.14f, -0.24f, 0.27f, -0.36f, 0.4f)
                lineToRelative(-0.16f, 0.18f)
                lineToRelative(-0.17f, 0.15f)
                arcToRelative(4.83f, 4.83f, 0f, false, true, -0.42f, 0.37f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -0.32f, 0.25f)
                lineToRelative(-0.3f, 0.22f)
                lineToRelative(-0.38f, 0.23f)
                arcToRelative(2.91f, 2.91f, 0f, false, true, -0.3f, 0.17f)
                lineToRelative(-0.37f, 0.19f)
                lineToRelative(-0.34f, 0.15f)
                lineToRelative(-0.36f, 0.13f)
                arcToRelative(2.84f, 2.84f, 0f, false, true, -0.38f, 0.13f)
                lineToRelative(-0.36f, 0.1f)
                curveToRelative(-0.14f, 0f, -0.26f, 0.07f, -0.4f, 0.09f)
                lineToRelative(-0.42f, 0.07f)
                lineToRelative(-0.35f, 0.05f)
                arcToRelative(7f, 7f, 0f, false, true, -0.79f, 0f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(20.69f)
                lineTo(128f, 107.31f)
                lineToRelative(-26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(40f, 83.31f)
                verticalLineTo(200f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
            }
        }.build()
        return _ChartLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineDown: ImageVector? = null
