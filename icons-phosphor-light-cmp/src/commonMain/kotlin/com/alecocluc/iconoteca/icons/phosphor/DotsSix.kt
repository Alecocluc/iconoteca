package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DotsSix: ImageVector
    get() {
        if (_DotsSix != null) {
            return _DotsSix!!
        }
        _DotsSix = ImageVector.Builder(
            name = "DotsSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(70f, 92f)
                arcTo(10f, 10f, 0f, true, true, 60f, 82f)
                arcTo(10f, 10f, 0f, false, true, 70f, 92f)
                close()
                moveToRelative(58f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 82f)
                close()
                moveToRelative(68f, 20f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 102f)
                close()
                moveTo(60f, 154f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 60f, 154f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 154f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 154f)
                close()
            }
        }.build()
        return _DotsSix!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSix: ImageVector? = null
