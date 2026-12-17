package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignRight: ImageVector
    get() {
        if (_AlignRight != null) {
            return _AlignRight!!
        }
        _AlignRight = ImageVector.Builder(
            name = "AlignRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(188f, 64f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 80f, 44f)
                horizontalLineToRelative(88f)
                arcTo(20f, 20f, 0f, false, true, 188f, 64f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(84f)
                verticalLineTo(96f)
                horizontalLineToRelative(80f)
                close()
                moveToRelative(24f, 88f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineTo(168f)
                arcTo(20f, 20f, 0f, false, true, 188f, 156f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(44f)
                verticalLineToRelative(28f)
                horizontalLineTo(164f)
                close()
            }
        }.build()
        return _AlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight: ImageVector? = null
