package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Hexagon32: ImageVector
    get() {
        if (_Hexagon32 != null) {
            return _Hexagon32!!
        }
        _Hexagon32 = ImageVector.Builder(
            name = "Hexagon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.62f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.85f, 0.48f)
                lineToRelative(-6.13f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.04f)
                lineToRelative(6.13f, 10f)
                curveToRelative(0.18f, 0.3f, 0.5f, 0.48f, 0.85f, 0.48f)
                horizontalLineToRelative(10.76f)
                arcToRelative(1f, 1f, 0f, false, false, 0.85f, -0.48f)
                lineToRelative(6.12f, -10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.04f)
                lineToRelative(-6.12f, -10f)
                arcToRelative(1f, 1f, 0f, false, false, -0.85f, -0.48f)
                horizontalLineTo(10.62f)
                close()
                moveToRelative(-2.56f, -0.57f)
                arcTo(3f, 3f, 0f, false, true, 10.62f, 3f)
                horizontalLineToRelative(10.76f)
                arcToRelative(3f, 3f, 0f, false, true, 2.56f, 1.43f)
                lineToRelative(6.12f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 3.14f)
                lineToRelative(-6.12f, 10f)
                arcTo(3f, 3f, 0f, false, true, 21.38f, 29f)
                horizontalLineTo(10.62f)
                arcToRelative(3f, 3f, 0f, false, true, -2.56f, -1.43f)
                lineToRelative(-6.12f, -10f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -3.14f)
                lineToRelative(6.12f, -10f)
                close()
            }
        }.build()
        return _Hexagon32!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon32: ImageVector? = null
