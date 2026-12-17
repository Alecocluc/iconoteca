package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Engine: ImageVector
    get() {
        if (_Engine != null) {
            return _Engine!!
        }
        _Engine = ImageVector.Builder(
            name = "Engine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 108f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(28f)
                horizontalLineTo(220f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(195.31f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, -1.17f)
                lineTo(157.17f, 71.51f)
                arcTo(11.93f, 11.93f, 0f, false, false, 148.69f, 68f)
                horizontalLineTo(124f)
                verticalLineTo(44f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(28f)
                verticalLineTo(68f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 80f)
                verticalLineToRelative(60f)
                horizontalLineTo(12f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(148f)
                horizontalLineTo(36f)
                verticalLineToRelative(24.69f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 3.51f, 8.48f)
                lineToRelative(35.32f, 35.32f)
                arcTo(11.93f, 11.93f, 0f, false, false, 83.31f, 220f)
                horizontalLineToRelative(65.38f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(35.32f, -35.32f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, -1.17f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(148f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 248f, 108f)
                close()
                moveToRelative(-36f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(195.31f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -8.48f, 3.51f)
                lineToRelative(-35.32f, 35.32f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, 1.17f)
                horizontalLineTo(83.31f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, -1.17f)
                lineTo(45.17f, 175.51f)
                arcTo(4f, 4f, 0f, false, true, 44f, 172.69f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(148.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineToRelative(35.32f, 35.32f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, 3.51f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Engine!!
    }

@Suppress("ObjectPropertyName")
private var _Engine: ImageVector? = null
