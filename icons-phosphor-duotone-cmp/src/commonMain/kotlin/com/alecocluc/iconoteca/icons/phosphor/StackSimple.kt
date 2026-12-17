package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.StackSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 104f)
                lineTo(128f, 168f)
                lineTo(16f, 104f)
                lineTo(128f, 40f)
                close()
            }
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
                moveTo(128f, 49.21f)
                lineTo(223.87f, 104f)
                lineTo(128f, 158.79f)
                lineTo(32.13f, 104f)
                close()
                moveTo(247f, 140f)
                arcTo(8f, 8f, 0f, false, true, 244f, 151f)
                lineTo(132f, 215f)
                arcToRelative(8f, 8f, 0f, false, true, -7.94f, 0f)
                lineTo(12f, 151f)
                arcTo(8f, 8f, 0f, true, true, 20f, 137.05f)
                lineToRelative(108f, 61.74f)
                lineToRelative(108f, -61.74f)
                arcTo(8f, 8f, 0f, false, true, 247f, 140f)
                close()
            }
        }.build()
        return _StackSimple!!
    }

@Suppress("ObjectPropertyName")
private var _StackSimple: ImageVector? = null
