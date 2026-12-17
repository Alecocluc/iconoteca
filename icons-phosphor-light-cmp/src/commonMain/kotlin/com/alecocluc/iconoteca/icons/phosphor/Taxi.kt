package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Taxi: ImageVector
    get() {
        if (_Taxi != null) {
            return _Taxi!!
        }
        _Taxi = ImageVector.Builder(
            name = "Taxi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 114f)
                horizontalLineTo(227.48f)
                lineToRelative(-28f, -48.95f)
                arcToRelative(14f, 14f, 0f, false, false, -12.15f, -7f)
                horizontalLineToRelative(-23.3f)
                lineTo(151.58f, 26.8f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, -13f, -8.8f)
                horizontalLineTo(117.42f)
                arcToRelative(13.93f, 13.93f, 0f, false, false, -13f, 8.8f)
                lineTo(91.94f, 58f)
                horizontalLineTo(68.64f)
                arcToRelative(14f, 14f, 0f, false, false, -12.15f, 7f)
                lineToRelative(-28f, 49f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(26f)
                verticalLineToRelative(82f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(190f)
                horizontalLineTo(178f)
                verticalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(126f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(115.56f, 31.26f)
                arcTo(2f, 2f, 0f, false, true, 117.42f, 30f)
                horizontalLineToRelative(21.16f)
                arcToRelative(2f, 2f, 0f, false, true, 1.86f, 1.26f)
                lineTo(151.14f, 58f)
                horizontalLineTo(104.86f)
                close()
                moveTo(66.91f, 71f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, -1f)
                horizontalLineTo(187.36f)
                arcToRelative(2f, 2f, 0f, false, true, 1.73f, 1f)
                lineToRelative(24.57f, 43f)
                horizontalLineTo(42.34f)
                close()
                moveTo(66f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineTo(66f)
                close()
                moveToRelative(150f, 2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 216f, 210f)
                close()
                moveToRelative(2f, -32f)
                horizontalLineTo(38f)
                verticalLineTo(126f)
                horizontalLineTo(218f)
                close()
                moveTo(58f, 152f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(64f)
                arcTo(6f, 6f, 0f, false, true, 58f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(176f)
                arcTo(6f, 6f, 0f, false, true, 170f, 152f)
                close()
            }
        }.build()
        return _Taxi!!
    }

@Suppress("ObjectPropertyName")
private var _Taxi: ImageVector? = null
