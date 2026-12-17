package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sliders: ImageVector
    get() {
        if (_Sliders != null) {
            return _Sliders!!
        }
        _Sliders = ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 102.06f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(62.06f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 67.88f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(169.94f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -67.88f)
                close()
                moveTo(56f, 148f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 56f, 148f)
                close()
                moveTo(164f, 88f)
                arcToRelative(36.07f, 36.07f, 0f, false, false, -24f, -33.94f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(54.06f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 67.88f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(121.94f)
                arcTo(36.07f, 36.07f, 0f, false, false, 164f, 88f)
                close()
                moveToRelative(-36f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 100f)
                close()
                moveToRelative(108f, 68f)
                arcToRelative(36.07f, 36.07f, 0f, false, false, -24f, -33.94f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(94.06f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, 67.88f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(201.94f)
                arcTo(36.07f, 36.07f, 0f, false, false, 236f, 168f)
                close()
                moveToRelative(-36f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 180f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
