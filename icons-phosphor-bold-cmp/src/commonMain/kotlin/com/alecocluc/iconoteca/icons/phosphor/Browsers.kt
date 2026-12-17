package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Browsers: ImageVector
    get() {
        if (_Browsers != null) {
            return _Browsers!!
        }
        _Browsers = ImageVector.Builder(
            name = "Browsers",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 32f)
                horizontalLineTo(76f)
                arcTo(20f, 20f, 0f, false, false, 56f, 52f)
                verticalLineTo(72f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 92f)
                verticalLineTo(204f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(184f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(52f)
                arcTo(20f, 20f, 0f, false, false, 220f, 32f)
                close()
                moveTo(176f, 96f)
                verticalLineToRelative(16f)
                horizontalLineTo(40f)
                verticalLineTo(96f)
                close()
                moveToRelative(0f, 104f)
                horizontalLineTo(40f)
                verticalLineTo(136f)
                horizontalLineTo(176f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(200f)
                verticalLineTo(92f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(80f)
                verticalLineTo(56f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Browsers!!
    }

@Suppress("ObjectPropertyName")
private var _Browsers: ImageVector? = null
