package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Television: ImageVector
    get() {
        if (_Television != null) {
            return _Television!!
        }
        _Television = ImageVector.Builder(
            name = "Television",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 66f)
                horizontalLineTo(142.48f)
                lineToRelative(37.76f, -37.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(128f, 63.51f)
                lineTo(84.24f, 19.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.48f)
                lineTo(113.52f, 66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 216f, 66f)
                close()
                moveTo(38f, 200f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(146f)
                verticalLineTo(202f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 200f)
                close()
                moveToRelative(180f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(158f)
                verticalLineTo(78f)
                horizontalLineToRelative(58f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-20f, -84f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 198f, 116f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 198f, 164f)
                close()
            }
        }.build()
        return _Television!!
    }

@Suppress("ObjectPropertyName")
private var _Television: ImageVector? = null
