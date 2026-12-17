package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Cross: ImageVector
    get() {
        if (_Cross != null) {
            return _Cross!!
        }
        _Cross = ImageVector.Builder(
            name = "Cross",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 68f)
                horizontalLineTo(164f)
                verticalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(112f)
                arcTo(20f, 20f, 0f, false, false, 92f, 32f)
                verticalLineTo(68f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(92f)
                verticalLineToRelative(84f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(140f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 200f, 68f)
                close()
                moveToRelative(-4f, 48f)
                horizontalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(84f)
                horizontalLineTo(116f)
                verticalLineTo(136f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(60f)
                verticalLineTo(92f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(36f)
                horizontalLineToRelative(24f)
                verticalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(36f)
                close()
            }
        }.build()
        return _Cross!!
    }

@Suppress("ObjectPropertyName")
private var _Cross: ImageVector? = null
