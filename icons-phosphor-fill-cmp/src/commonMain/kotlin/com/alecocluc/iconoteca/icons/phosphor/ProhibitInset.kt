package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ProhibitInset: ImageVector
    get() {
        if (_ProhibitInset != null) {
            return _ProhibitInset!!
        }
        _ProhibitInset = ImageVector.Builder(
            name = "ProhibitInset",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(37.66f, 141.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-64f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(64f, 64f)
                arcTo(8f, 8f, 0f, false, true, 165.66f, 165.66f)
                close()
            }
        }.build()
        return _ProhibitInset!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitInset: ImageVector? = null
