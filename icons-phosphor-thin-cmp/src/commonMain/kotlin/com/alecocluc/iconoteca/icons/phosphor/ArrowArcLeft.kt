package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowArcLeft: ImageVector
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
                moveTo(228f, 184f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcTo(92f, 92f, 0f, false, false, 63f, 119f)
                lineTo(33.7f, 148f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(54.39f)
                lineToRelative(29.3f, -29.11f)
                arcTo(100f, 100f, 0f, false, true, 228f, 184f)
                close()
            }
        }.build()
        return _ArrowArcLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowArcLeft: ImageVector? = null
