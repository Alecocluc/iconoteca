package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GenderMale: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(154.91f, 202.91f)
                arcToRelative(72f, 72f, 0f, true, true, 0f, -101.82f)
                arcTo(72f, 72f, 0f, false, true, 154.91f, 202.91f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 32f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(28.69f)
                lineTo(154.62f, 90.07f)
                arcToRelative(80f, 80f, 0f, true, false, 11.31f, 11.31f)
                lineTo(208f, 59.32f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 216f, 32f)
                close()
                moveTo(149.24f, 197.29f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -90.53f)
                arcTo(64.1f, 64.1f, 0f, false, true, 149.24f, 197.29f)
                close()
            }
        }.build()
        return _GenderMale!!
    }

@Suppress("ObjectPropertyName")
private var _GenderMale: ImageVector? = null
