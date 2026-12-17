package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GenderMale: ImageVector
    get() {
        if (_GenderMale != null) {
            return _GenderMale!!
        }
        _GenderMale = ImageVector.Builder(
            name = "GenderMale",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(38.35f)
                lineTo(154.82f, 95.52f)
                arcToRelative(76f, 76f, 0f, true, false, 5.66f, 5.66f)
                lineTo(212f, 49.66f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 216f, 36f)
                close()
                moveTo(152.07f, 200.11f)
                arcToRelative(68f, 68f, 0f, true, true, 0f, -96.18f)
                arcTo(68.08f, 68.08f, 0f, false, true, 152.07f, 200.11f)
                close()
            }
        }.build()
        return _GenderMale!!
    }

@Suppress("ObjectPropertyName")
private var _GenderMale: ImageVector? = null
