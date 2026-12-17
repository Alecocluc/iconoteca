package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignLeft: ImageVector
    get() {
        if (_AlignLeft != null) {
            return _AlignLeft!!
        }
        _AlignLeft = ImageVector.Builder(
            name = "AlignLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(16f, 60f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 88f, 44f)
                horizontalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(88f)
                arcTo(20f, 20f, 0f, false, true, 68f, 100f)
                close()
                moveToRelative(24f, -4f)
                horizontalLineToRelative(80f)
                verticalLineTo(68f)
                horizontalLineTo(92f)
                close()
                moveToRelative(144f, 60f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 156f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(92f)
                verticalLineToRelative(28f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _AlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft: ImageVector? = null
