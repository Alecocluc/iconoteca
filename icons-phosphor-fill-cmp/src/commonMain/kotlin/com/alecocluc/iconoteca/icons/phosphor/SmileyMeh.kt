package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SmileyMeh: ImageVector
    get() {
        if (_SmileyMeh != null) {
            return _SmileyMeh!!
        }
        _SmileyMeh = ImageVector.Builder(
            name = "SmileyMeh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.13f, 104.13f, 0f, false, false, 128f, 24f)
                close()
                moveTo(92f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 96f)
                close()
                moveToRelative(76f, 72f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(-4f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 120f)
                close()
            }
        }.build()
        return _SmileyMeh!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyMeh: ImageVector? = null
