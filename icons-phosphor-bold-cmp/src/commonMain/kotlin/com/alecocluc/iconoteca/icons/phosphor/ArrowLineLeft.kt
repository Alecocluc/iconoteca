package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLineLeft: ImageVector
    get() {
        if (_ArrowLineLeft != null) {
            return _ArrowLineLeft!!
        }
        _ArrowLineLeft = ImageVector.Builder(
            name = "ArrowLineLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(109f)
                lineToRelative(51.52f, 51.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(109f, 116f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 128f)
                close()
                moveTo(40f, 28f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 40f, 28f)
                close()
            }
        }.build()
        return _ArrowLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineLeft: ImageVector? = null
