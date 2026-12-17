package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SquareLogo: ImageVector
    get() {
        if (_SquareLogo != null) {
            return _SquareLogo!!
        }
        _SquareLogo = ImageVector.Builder(
            name = "SquareLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(96f, 172f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 84f, 96f)
                verticalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, false, 96f, 172f)
                close()
                moveToRelative(12f, -64f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(108f)
                close()
            }
        }.build()
        return _SquareLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SquareLogo: ImageVector? = null
