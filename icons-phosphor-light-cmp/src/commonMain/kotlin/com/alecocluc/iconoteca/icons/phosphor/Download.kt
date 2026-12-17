package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Download: ImageVector
    get() {
        if (_Download != null) {
            return _Download!!
        }
        _Download = ImageVector.Builder(
            name = "Download",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(136f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(136f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(14f, 14f, 0f, false, true, 238f, 136f)
                close()
                moveToRelative(-114.24f, -3.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(48f, -48f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(134f, 113.51f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(89.51f)
                lineTo(84.24f, 75.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
                moveTo(198f, 168f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 198f, 168f)
                close()
            }
        }.build()
        return _Download!!
    }

@Suppress("ObjectPropertyName")
private var _Download: ImageVector? = null
