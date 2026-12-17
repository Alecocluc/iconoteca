package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsInSimple: ImageVector
    get() {
        if (_ArrowsInSimple != null) {
            return _ArrowsInSimple!!
        }
        _ArrowsInSimple = ImageVector.Builder(
            name = "ArrowsInSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 56.48f)
                lineTo(177f, 96f)
                horizontalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(60f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(79f)
                lineToRelative(39.51f, -39.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
                moveTo(108f, 136f)
                horizontalLineTo(60f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(79f)
                lineTo(39.51f, 199.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(96f, 177f)
                verticalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(148f)
                arcTo(12f, 12f, 0f, false, false, 108f, 136f)
                close()
            }
        }.build()
        return _ArrowsInSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInSimple: ImageVector? = null
