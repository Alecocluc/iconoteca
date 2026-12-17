package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowArcLeft: ImageVector
    get() {
        if (_ArrowArcLeft != null) {
            return _ArrowArcLeft!!
        }
        _ArrowArcLeft = ImageVector.Builder(
            name = "ArrowArcLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcTo(88f, 88f, 0f, false, false, 65.78f, 121.78f)
                lineTo(43.4f, 144f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(44.77f)
                lineToRelative(22.48f, -22.33f)
                arcTo(104f, 104f, 0f, false, true, 232f, 184f)
                close()
            }
        }.build()
        return _ArrowArcLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcLeft: ImageVector? = null
