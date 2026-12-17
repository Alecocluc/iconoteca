package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberCircleFour: ImageVector
    get() {
        if (_NumberCircleFour != null) {
            return _NumberCircleFour!!
        }
        _NumberCircleFour = ImageVector.Builder(
            name = "NumberCircleFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(40f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -7.59f, -10.53f)
                lineToRelative(24f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, 5.06f)
                lineTo(107.1f, 136f)
                horizontalLineTo(136f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 168f, 144f)
                close()
            }
        }.build()
        return _NumberCircleFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFour: ImageVector? = null
