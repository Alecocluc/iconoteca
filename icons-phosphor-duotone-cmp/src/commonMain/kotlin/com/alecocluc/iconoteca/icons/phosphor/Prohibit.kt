package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Prohibit: ImageVector
    get() {
        if (_Prohibit != null) {
            return _Prohibit!!
        }
        _Prohibit = ImageVector.Builder(
            name = "Prohibit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(88f, 104f)
                arcToRelative(87.56f, 87.56f, 0f, false, true, -20.41f, 56.28f)
                lineTo(71.72f, 60.4f)
                arcTo(88f, 88f, 0f, false, true, 216f, 128f)
                close()
                moveTo(40f, 128f)
                arcTo(87.56f, 87.56f, 0f, false, true, 60.41f, 71.72f)
                lineTo(184.28f, 195.6f)
                arcTo(88f, 88f, 0f, false, true, 40f, 128f)
                close()
            }
        }.build()
        return _Prohibit!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibit: ImageVector? = null
