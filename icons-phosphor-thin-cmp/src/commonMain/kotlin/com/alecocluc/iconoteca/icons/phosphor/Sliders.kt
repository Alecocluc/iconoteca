package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Sliders: ImageVector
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
                moveTo(60f, 108.29f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(68.29f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 55.42f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(163.71f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -55.42f)
                close()
                moveTo(56f, 156f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 56f, 156f)
                close()
                moveToRelative(76f, -95.71f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(60.29f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 55.42f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(115.71f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -55.42f)
                close()
                moveTo(128f, 108f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 108f)
                close()
                moveToRelative(100f, 60f)
                arcToRelative(28f, 28f, 0f, false, false, -24f, -27.71f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(140.29f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 55.42f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(195.71f)
                arcTo(28f, 28f, 0f, false, false, 228f, 168f)
                close()
                moveToRelative(-28f, 20f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 200f, 188f)
                close()
            }
        }.build()
        return _Sliders!!
    }

@Suppress("ObjectPropertyName")
private var _Sliders: ImageVector? = null
