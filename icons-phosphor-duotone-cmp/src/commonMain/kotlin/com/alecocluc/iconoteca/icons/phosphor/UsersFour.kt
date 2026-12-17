package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UsersFour: ImageVector
    get() {
        if (_UsersFour != null) {
            return _UsersFour!!
        }
        _UsersFour = ImageVector.Builder(
            name = "UsersFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(112f, 168f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 112f, 168f)
                close()
                moveTo(80f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 80f, 32f)
                close()
                moveToRelative(96f, 104f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 176f, 136f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 176f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.2f, 126.4f)
                arcToRelative(8f, 8f, 0f, false, false, 11.2f, -1.6f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 11.2f, 1.59f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, 1.59f, -1.59f)
                horizontalLineToRelative(0f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 12.8f, -9.61f)
                arcTo(67.85f, 67.85f, 0f, false, false, 203f, 93.51f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcToRelative(67.27f, 67.27f, 0f, false, false, -21f, 14.31f)
                arcToRelative(67.27f, 67.27f, 0f, false, false, -21f, -14.31f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcTo(67.88f, 67.88f, 0f, false, false, 25.6f, 115.2f)
                arcTo(8f, 8f, 0f, false, false, 27.2f, 126.4f)
                close()
                moveTo(176f, 40f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 40f)
                close()
                moveTo(80f, 40f)
                arcTo(24f, 24f, 0f, true, true, 56f, 64f)
                arcTo(24f, 24f, 0f, false, true, 80f, 40f)
                close()
                moveTo(203f, 197.51f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcToRelative(67.27f, 67.27f, 0f, false, false, -21f, 14.31f)
                arcToRelative(67.27f, 67.27f, 0f, false, false, -21f, -14.31f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcTo(67.88f, 67.88f, 0f, false, false, 25.6f, 219.2f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, 9.6f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 11.2f, 1.59f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, 1.59f, -1.59f)
                horizontalLineToRelative(0f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 12.8f, -9.61f)
                arcTo(67.85f, 67.85f, 0f, false, false, 203f, 197.51f)
                close()
                moveTo(80f, 144f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 80f, 144f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 144f)
                close()
            }
        }.build()
        return _UsersFour!!
    }

@Suppress("ObjectPropertyName")
private var _UsersFour: ImageVector? = null
