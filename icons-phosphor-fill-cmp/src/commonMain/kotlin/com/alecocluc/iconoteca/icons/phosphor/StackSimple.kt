package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.StackSimple: ImageVector
    get() {
        if (_StackSimple != null) {
            return _StackSimple!!
        }
        _StackSimple = ImageVector.Builder(
            name = "StackSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 111f)
                lineToRelative(112f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 7.94f, 0f)
                lineToRelative(112f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.9f)
                lineToRelative(-112f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -7.94f, 0f)
                lineToRelative(-112f, 64f)
                arcTo(8f, 8f, 0f, false, false, 12f, 111f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 137.05f)
                lineTo(128f, 198.79f)
                lineTo(20f, 137.05f)
                arcTo(8f, 8f, 0f, true, false, 12f, 151f)
                lineToRelative(112f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 7.94f, 0f)
                lineToRelative(112f, -64f)
                arcToRelative(8f, 8f, 0f, true, false, -7.94f, -13.9f)
                close()
            }
        }.build()
        return _StackSimple!!
    }

@Suppress("ObjectPropertyName")
private var _StackSimple: ImageVector? = null
