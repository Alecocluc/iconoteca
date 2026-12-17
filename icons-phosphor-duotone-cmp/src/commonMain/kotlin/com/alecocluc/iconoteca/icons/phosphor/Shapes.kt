package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Shapes: ImageVector
    get() {
        if (_Shapes != null) {
            return _Shapes!!
        }
        _Shapes = ImageVector.Builder(
            name = "Shapes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(64f, 64f)
                lineToRelative(40f, 120f)
                horizontalLineTo(24f)
                close()
                moveTo(200f, 76f)
                arcToRelative(44f, 44f, 0f, true, false, -44f, 44f)
                arcTo(44f, 44f, 0f, false, false, 200f, 76f)
                close()
                moveToRelative(-64f, 76f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(88f)
                verticalLineTo(152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 144f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 224f, 144f)
                close()
                moveToRelative(-8f, 56f)
                horizontalLineTo(144f)
                verticalLineTo(160f)
                horizontalLineToRelative(72f)
                close()
                moveTo(71.59f, 61.47f)
                arcToRelative(8f, 8f, 0f, false, false, -15.18f, 0f)
                lineToRelative(-40f, 120f)
                arcTo(8f, 8f, 0f, false, false, 24f, 192f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 7.59f, -10.53f)
                close()
                moveTo(35.1f, 176f)
                lineTo(64f, 89.3f)
                lineTo(92.9f, 176f)
                close()
                moveTo(208f, 76f)
                arcToRelative(52f, 52f, 0f, true, false, -52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, false, 208f, 76f)
                close()
                moveToRelative(-88f, 0f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, 36f)
                arcTo(36f, 36f, 0f, false, true, 120f, 76f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
