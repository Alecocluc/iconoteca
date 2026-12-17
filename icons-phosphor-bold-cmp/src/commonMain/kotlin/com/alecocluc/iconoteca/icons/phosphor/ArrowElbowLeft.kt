package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowLeft: ImageVector
    get() {
        if (_ArrowElbowLeft != null) {
            return _ArrowElbowLeft!!
        }
        _ArrowElbowLeft = ImageVector.Builder(
            name = "ArrowElbowLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 104.49f)
                lineToRelative(-96f, 96f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(36f, 109f)
                verticalLineToRelative(43f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 24f, 68f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(53f)
                lineToRelative(83f, 83f)
                lineToRelative(87.51f, -87.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _ArrowElbowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeft: ImageVector? = null
