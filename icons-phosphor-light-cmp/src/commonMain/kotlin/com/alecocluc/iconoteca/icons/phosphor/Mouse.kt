package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Mouse: ImageVector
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
                moveTo(144f, 18f)
                horizontalLineTo(112f)
                arcTo(62.07f, 62.07f, 0f, false, false, 50f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(62.07f, 62.07f, 0f, false, false, 62f, 62f)
                horizontalLineToRelative(32f)
                arcToRelative(62.07f, 62.07f, 0f, false, false, 62f, -62f)
                verticalLineTo(80f)
                arcTo(62.07f, 62.07f, 0f, false, false, 144f, 18f)
                close()
                moveToRelative(50f, 62f)
                verticalLineToRelative(26f)
                horizontalLineTo(134f)
                verticalLineTo(30f)
                horizontalLineToRelative(10f)
                arcTo(50.06f, 50.06f, 0f, false, true, 194f, 80f)
                close()
                moveTo(112f, 30f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(76f)
                horizontalLineTo(62f)
                verticalLineTo(80f)
                arcTo(50.06f, 50.06f, 0f, false, true, 112f, 30f)
                close()
                moveToRelative(32f, 196f)
                horizontalLineTo(112f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, -50f)
                verticalLineTo(118f)
                horizontalLineTo(194f)
                verticalLineToRelative(58f)
                arcTo(50.06f, 50.06f, 0f, false, true, 144f, 226f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
