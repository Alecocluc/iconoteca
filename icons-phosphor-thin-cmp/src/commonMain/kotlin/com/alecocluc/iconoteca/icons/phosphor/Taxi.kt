package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Taxi: ImageVector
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
                moveTo(240f, 116f)
                horizontalLineTo(226.32f)
                lineTo(197.78f, 66.05f)
                arcToRelative(12f, 12f, 0f, false, false, -10.42f, -6f)
                horizontalLineTo(162.71f)
                lineToRelative(-13f, -32.46f)
                arcTo(12f, 12f, 0f, false, false, 138.58f, 20f)
                horizontalLineTo(117.42f)
                arcToRelative(12f, 12f, 0f, false, false, -11.15f, 7.54f)
                lineTo(93.29f, 60f)
                horizontalLineTo(68.64f)
                arcToRelative(12f, 12f, 0f, false, false, -10.42f, 6f)
                lineTo(29.68f, 116f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(28f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineTo(180f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(124f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(113.7f, 30.51f)
                arcTo(4f, 4f, 0f, false, true, 117.42f, 28f)
                horizontalLineToRelative(21.16f)
                arcToRelative(4f, 4f, 0f, false, true, 3.72f, 2.51f)
                lineTo(154.09f, 60f)
                horizontalLineTo(101.91f)
                close()
                moveTo(65.17f, 70f)
                arcToRelative(4f, 4f, 0f, false, true, 3.47f, -2f)
                horizontalLineTo(187.36f)
                arcToRelative(4f, 4f, 0f, false, true, 3.47f, 2f)
                lineToRelative(26.28f, 46f)
                horizontalLineTo(38.89f)
                close()
                moveTo(68f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineTo(68f)
                close()
                moveToRelative(148f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 216f, 212f)
                close()
                moveToRelative(4f, -32f)
                horizontalLineTo(36f)
                verticalLineTo(124f)
                horizontalLineTo(220f)
                close()
                moveTo(60f, 152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 60f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(176f)
                arcTo(4f, 4f, 0f, false, true, 172f, 152f)
                close()
            }
        }.build()
        return _Taxi!!
    }

@Suppress("ObjectPropertyName")
private var _Taxi: ImageVector? = null
