package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLineDown: ImageVector
    get() {
        if (_ArrowLineDown != null) {
            return _ArrowLineDown!!
        }
        _ArrowLineDown = ImageVector.Builder(
            name = "ArrowLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(47.51f, 112.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 147f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(147f)
                lineToRelative(51.51f, -51.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-72f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
                moveTo(216f, 204f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _ArrowLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDown: ImageVector? = null
