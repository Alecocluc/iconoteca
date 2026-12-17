package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartLineDown: ImageVector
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
            ) {
                moveTo(228f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(62.34f)
                lineToRelative(60f, 60f)
                lineToRelative(29.17f, -29.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(196f, 158.34f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4.13f, 4.13f, 0f, false, true, -0.08f, 0.78f)
                arcToRelative(3.37f, 3.37f, 0f, false, true, -0.1f, 0.34f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, -0.13f, 0.41f)
                arcToRelative(2.87f, 2.87f, 0f, false, true, -0.2f, 0.39f)
                curveToRelative(-0.05f, 0.1f, -0.1f, 0.2f, -0.16f, 0.3f)
                arcToRelative(4.19f, 4.19f, 0f, false, true, -1.11f, 1.11f)
                lineToRelative(-0.31f, 0.16f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.38f, 0.2f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, -0.41f, 0.13f)
                arcToRelative(3.37f, 3.37f, 0f, false, true, -0.34f, 0.1f)
                arcToRelative(4.13f, 4.13f, 0f, false, true, -0.78f, 0.08f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(30.34f)
                lineTo(128f, 101.66f)
                lineTo(98.83f, 130.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(36f, 73.66f)
                verticalLineTo(204f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 208f)
                close()
            }
        }.build()
        return _ChartLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineDown: ImageVector? = null
