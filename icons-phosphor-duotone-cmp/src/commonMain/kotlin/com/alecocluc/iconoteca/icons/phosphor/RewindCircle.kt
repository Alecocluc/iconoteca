package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RewindCircle: ImageVector
    get() {
        if (_RewindCircle != null) {
            return _RewindCircle!!
        }
        _RewindCircle = ImageVector.Builder(
            name = "RewindCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96f, 96f, 0f, false, false, 128f, 32f)
                close()
                moveTo(112f, 160f)
                lineTo(64f, 128f)
                lineToRelative(48f, -32f)
                close()
                moveToRelative(64f, 0f)
                lineToRelative(-48f, -32f)
                lineToRelative(48f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveTo(179.77f, 89f)
                arcToRelative(8f, 8f, 0f, false, false, -8.21f, 0.39f)
                lineToRelative(-48f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 13.32f)
                lineToRelative(48f, 32f)
                arcTo(8f, 8f, 0f, false, false, 176f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 179.77f, 89f)
                close()
                moveTo(168f, 145.05f)
                lineTo(142.42f, 128f)
                lineTo(168f, 111f)
                close()
                moveTo(115.77f, 89f)
                arcToRelative(8f, 8f, 0f, false, false, -8.21f, 0.39f)
                lineToRelative(-48f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 13.32f)
                lineToRelative(48f, 32f)
                arcTo(8f, 8f, 0f, false, false, 112f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 115.77f, 89f)
                close()
                moveTo(104f, 145.05f)
                lineTo(78.42f, 128f)
                lineTo(104f, 111f)
                close()
            }
        }.build()
        return _RewindCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RewindCircle: ImageVector? = null
