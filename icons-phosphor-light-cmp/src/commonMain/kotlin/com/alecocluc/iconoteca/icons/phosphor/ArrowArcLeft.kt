package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowArcLeft: ImageVector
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
                moveTo(230f, 184f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcTo(90f, 90f, 0f, false, false, 64.36f, 120.36f)
                lineTo(38.55f, 146f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(49.58f)
                lineToRelative(25.89f, -25.72f)
                arcTo(102f, 102f, 0f, false, true, 230f, 184f)
                close()
            }
        }.build()
        return _ArrowArcLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcLeft: ImageVector? = null
