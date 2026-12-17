package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignTop: ImageVector
    get() {
        if (_AlignTop != null) {
            return _AlignTop!!
        }
        _AlignTop = ImageVector.Builder(
            name = "AlignTop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 40f)
                close()
                moveTo(212f, 88f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(36f)
                arcTo(20f, 20f, 0f, false, true, 212f, 88f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(160f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(28f)
                close()
                moveToRelative(-68f, -4f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, true, 64f, 68f)
                horizontalLineToRelative(36f)
                arcTo(20f, 20f, 0f, false, true, 120f, 88f)
                close()
                moveTo(96f, 92f)
                horizontalLineTo(68f)
                verticalLineTo(212f)
                horizontalLineTo(96f)
                close()
            }
        }.build()
        return _AlignTop!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTop: ImageVector? = null
