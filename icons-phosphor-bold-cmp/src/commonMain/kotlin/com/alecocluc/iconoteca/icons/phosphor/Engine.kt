package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Engine: ImageVector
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
                moveTo(244f, 112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                horizontalLineTo(216f)
                verticalLineToRelative(-8f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(185f)
                lineTo(150.83f, 77.86f)
                arcTo(19.86f, 19.86f, 0f, false, false, 136.69f, 72f)
                horizontalLineTo(124f)
                verticalLineTo(56f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(84f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(16f)
                verticalLineTo(72f)
                horizontalLineTo(60f)
                arcTo(20f, 20f, 0f, false, false, 40f, 92f)
                verticalLineToRelative(48f)
                horizontalLineTo(24f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(40f)
                verticalLineToRelative(12.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 5.86f, 14.14f)
                lineToRelative(35.31f, 35.31f)
                arcTo(19.86f, 19.86f, 0f, false, false, 95.31f, 232f)
                horizontalLineToRelative(41.38f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 14.14f, -5.86f)
                lineTo(185f, 192f)
                horizontalLineToRelative(11f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(124f)
                arcTo(12f, 12f, 0f, false, false, 244f, 112f)
                close()
                moveToRelative(-52f, 56f)
                horizontalLineToRelative(-8.69f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, -14.14f, 5.86f)
                lineTo(135f, 208f)
                horizontalLineTo(97f)
                lineTo(64f, 175f)
                verticalLineTo(96f)
                horizontalLineToRelative(71f)
                lineToRelative(34.14f, 34.14f)
                arcTo(19.86f, 19.86f, 0f, false, false, 183.31f, 136f)
                horizontalLineTo(192f)
                close()
            }
        }.build()
        return _Engine!!
    }

@Suppress("ObjectPropertyName")
private var _Engine: ImageVector? = null
