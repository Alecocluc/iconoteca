package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChartLineDown: ImageVector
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
                moveTo(230f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(61.52f)
                lineToRelative(58f, 58f)
                lineToRelative(27.76f, -27.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(194f, 153.52f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(5.62f, 5.62f, 0f, false, true, -0.11f, 1.1f)
                verticalLineToRelative(0.06f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -0.31f, 1.05f)
                lineToRelative(0f, 0.07f)
                arcToRelative(6.13f, 6.13f, 0f, false, true, -0.52f, 1f)
                lineToRelative(0f, 0.06f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -1.68f, 1.68f)
                lineToRelative(-0.06f, 0f)
                arcToRelative(6.13f, 6.13f, 0f, false, true, -1f, 0.52f)
                lineToRelative(-0.07f, 0f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -1.05f, 0.31f)
                horizontalLineToRelative(-0.06f)
                arcToRelative(5.62f, 5.62f, 0f, false, true, -1.1f, 0.11f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(25.52f)
                lineTo(128f, 104.49f)
                lineToRelative(-27.76f, 27.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(38f, 78.48f)
                verticalLineTo(202f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 208f)
                close()
            }
        }.build()
        return _ChartLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineDown: ImageVector? = null
