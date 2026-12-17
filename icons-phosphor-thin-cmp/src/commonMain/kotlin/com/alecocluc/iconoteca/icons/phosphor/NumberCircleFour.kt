package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleFour: ImageVector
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
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(36f, -76f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(148f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(148f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -3.79f, -5.26f)
                lineToRelative(24f, -72f)
                arcToRelative(4f, 4f, 0f, true, true, 7.58f, 2.52f)
                lineTo(101.55f, 140f)
                horizontalLineTo(140f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 164f, 144f)
                close()
            }
        }.build()
        return _NumberCircleFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFour: ImageVector? = null
