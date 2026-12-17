package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowRight: ImageVector
    get() {
        if (_ArrowElbowRight != null) {
            return _ArrowElbowRight!!
        }
        _ArrowElbowRight = ImageVector.Builder(
            name = "ArrowElbowRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(109f)
                lineToRelative(-91.51f, 91.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-96f, -96f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(120f, 175f)
                lineToRelative(83f, -83f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(72f)
                arcTo(12f, 12f, 0f, false, true, 244f, 80f)
                close()
            }
        }.build()
        return _ArrowElbowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRight: ImageVector? = null
