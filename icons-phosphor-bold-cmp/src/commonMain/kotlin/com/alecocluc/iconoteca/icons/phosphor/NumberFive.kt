package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberFive: ImageVector
    get() {
        if (_NumberFive != null) {
            return _NumberFive!!
        }
        _NumberFive = ImageVector.Builder(
            name = "NumberFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 160f)
                arcTo(60f, 60f, 0f, false, true, 80f, 204.72f)
                arcToRelative(12f, 12f, 0f, true, true, 16f, -17.88f)
                arcToRelative(36f, 36f, 0f, true, false, 0.69f, -54.28f)
                arcToRelative(12f, 12f, 0f, false, true, -19.54f, -11.49f)
                lineTo(92.23f, 45.65f)
                arcTo(12f, 12f, 0f, false, true, 104f, 36f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(113.84f)
                lineToRelative(-8.36f, 41.79f)
                arcTo(60f, 60f, 0f, false, true, 180f, 160f)
                close()
            }
        }.build()
        return _NumberFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFive: ImageVector? = null
