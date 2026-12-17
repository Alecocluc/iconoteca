package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.69f, 99.31f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.63f)
                lineToRelative(64f, -64f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 22.63f)
                lineToRelative(-64f, 64f)
                arcToRelative(16f, 16f, 0f, false, true, -22.63f, 0f)
                close()
                moveToRelative(190.63f, 17.37f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineToRelative(-64f, 64f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.62f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(64f, -64f)
                arcTo(16f, 16f, 0f, false, false, 243.32f, 116.68f)
                close()
                moveTo(205.66f, 98.34f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 0f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.31f)
                lineTo(103f, 130.34f)
                lineTo(28.69f, 204.69f)
                arcToRelative(16f, 16f, 0f, false, false, 22.62f, 22.62f)
                lineTo(125.66f, 153f)
                lineToRelative(12.69f, 12.69f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 0f)
                lineToRelative(56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 205.66f, 98.34f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
