package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Mouse: ImageVector
    get() {
        if (_Mouse != null) {
            return _Mouse!!
        }
        _Mouse = ImageVector.Builder(
            name = "Mouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 20f)
                horizontalLineTo(112f)
                arcTo(60.07f, 60.07f, 0f, false, false, 52f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, 60f)
                horizontalLineToRelative(32f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                verticalLineTo(80f)
                arcTo(60.07f, 60.07f, 0f, false, false, 144f, 20f)
                close()
                moveToRelative(52f, 60f)
                verticalLineToRelative(28f)
                horizontalLineTo(132f)
                verticalLineTo(28f)
                horizontalLineToRelative(12f)
                arcTo(52.06f, 52.06f, 0f, false, true, 196f, 80f)
                close()
                moveTo(112f, 28f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(80f)
                horizontalLineTo(60f)
                verticalLineTo(80f)
                arcTo(52.06f, 52.06f, 0f, false, true, 112f, 28f)
                close()
                moveToRelative(32f, 200f)
                horizontalLineTo(112f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                verticalLineTo(116f)
                horizontalLineTo(196f)
                verticalLineToRelative(60f)
                arcTo(52.06f, 52.06f, 0f, false, true, 144f, 228f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
