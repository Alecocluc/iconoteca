package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Medal: ImageVector
    get() {
        if (_Medal != null) {
            return _Medal!!
        }
        _Medal = ImageVector.Builder(
            name = "Medal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 96f)
                arcTo(88f, 88f, 0f, true, false, 72f, 163.83f)
                verticalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 11.58f, 7.16f)
                lineTo(128f, 225f)
                lineToRelative(44.43f, 22.21f)
                arcTo(8.07f, 8.07f, 0f, false, false, 176f, 248f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(163.83f)
                arcTo(87.85f, 87.85f, 0f, false, false, 216f, 96f)
                close()
                moveTo(56f, 96f)
                arcToRelative(72f, 72f, 0f, true, true, 72f, 72f)
                arcTo(72.08f, 72.08f, 0f, false, true, 56f, 96f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, 56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 72f, 96f)
                close()
            }
        }.build()
        return _Medal!!
    }

@Suppress("ObjectPropertyName")
private var _Medal: ImageVector? = null
