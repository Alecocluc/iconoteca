package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Browsers: ImageVector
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
                moveTo(216f, 42f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 56f)
                verticalLineTo(74f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 88f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(182f)
                horizontalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveTo(40f, 86f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(18f)
                horizontalLineTo(38f)
                verticalLineTo(88f)
                arcTo(2f, 2f, 0f, false, true, 40f, 86f)
                close()
                moveTo(186f, 200f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(118f)
                horizontalLineTo(186f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(198f)
                verticalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(70f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Browsers!!
    }

@Suppress("ObjectPropertyName")
private var _Browsers: ImageVector? = null
