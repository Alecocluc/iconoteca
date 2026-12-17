package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignBottom: ImageVector
    get() {
        if (_AlignBottom != null) {
            return _AlignBottom!!
        }
        _AlignBottom = ImageVector.Builder(
            name = "AlignBottom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 216f)
                close()
                moveToRelative(-92f, -48f)
                verticalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(156f)
                arcTo(20f, 20f, 0f, false, true, 136f, 168f)
                close()
                moveToRelative(24f, -4f)
                horizontalLineToRelative(28f)
                verticalLineTo(84f)
                horizontalLineTo(160f)
                close()
                moveTo(44f, 168f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 64f, 20f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(168f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 44f, 168f)
                close()
                moveToRelative(24f, -4f)
                horizontalLineTo(96f)
                verticalLineTo(44f)
                horizontalLineTo(68f)
                close()
            }
        }.build()
        return _AlignBottom!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottom: ImageVector? = null
