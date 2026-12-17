package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Percent: ImageVector
    get() {
        if (_Percent != null) {
            return _Percent!!
        }
        _Percent = ImageVector.Builder(
            name = "Percent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 172f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 172f)
                close()
                moveTo(92f, 96f)
                arcTo(12f, 12f, 0f, true, false, 80f, 84f)
                arcTo(12f, 12f, 0f, false, false, 92f, 96f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(64f, 84f)
                arcTo(28f, 28f, 0f, true, false, 92f, 56f)
                arcTo(28f, 28f, 0f, false, false, 64f, 84f)
                close()
                moveToRelative(128f, 88f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 192f, 172f)
                close()
                moveTo(189.66f, 66.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-112f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(112f, -112f)
                arcTo(8f, 8f, 0f, false, false, 189.66f, 66.34f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
