package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 188f)
                horizontalLineTo(204f)
                verticalLineTo(172f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 11.64f, -14.91f)
                lineToRelative(-32f, -128f)
                arcToRelative(12f, 12f, 0f, false, false, -23.28f, 0f)
                lineToRelative(-32f, 128f)
                arcTo(12f, 12f, 0f, false, false, 160f, 172f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(16f)
                horizontalLineTo(116f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                verticalLineToRelative(12f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(192f, 81.48f)
                lineTo(208.63f, 148f)
                horizontalLineTo(175.37f)
                close()
                moveTo(56f, 140f)
                horizontalLineTo(92f)
                verticalLineToRelative(12f)
                horizontalLineTo(56f)
                close()
                moveToRelative(0f, 36f)
                horizontalLineTo(92f)
                verticalLineToRelative(12f)
                horizontalLineTo(56f)
                close()
                moveToRelative(60f, -76f)
                arcTo(32f, 32f, 0f, true, false, 84f, 68f)
                arcTo(32f, 32f, 0f, false, false, 116f, 100f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 116f, 60f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
