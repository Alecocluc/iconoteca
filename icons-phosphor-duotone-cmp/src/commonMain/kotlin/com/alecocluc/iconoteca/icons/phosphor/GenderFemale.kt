package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GenderFemale: ImageVector
    get() {
        if (_GenderFemale != null) {
            return _GenderFemale!!
        }
        _GenderFemale = ImageVector.Builder(
            name = "GenderFemale",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 96f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, -72f)
                arcTo(72f, 72f, 0f, false, true, 200f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 96f)
                arcToRelative(80f, 80f, 0f, true, false, -88f, 79.6f)
                verticalLineTo(200f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(175.6f)
                arcTo(80.11f, 80.11f, 0f, false, false, 208f, 96f)
                close()
                moveTo(64f, 96f)
                arcToRelative(64f, 64f, 0f, true, true, 64f, 64f)
                arcTo(64.07f, 64.07f, 0f, false, true, 64f, 96f)
                close()
            }
        }.build()
        return _GenderFemale!!
    }

@Suppress("ObjectPropertyName")
private var _GenderFemale: ImageVector? = null
