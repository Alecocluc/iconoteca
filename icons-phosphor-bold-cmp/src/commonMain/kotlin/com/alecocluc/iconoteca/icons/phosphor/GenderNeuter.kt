package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GenderNeuter: ImageVector
    get() {
        if (_GenderNeuter != null) {
            return _GenderNeuter!!
        }
        _GenderNeuter = ImageVector.Builder(
            name = "GenderNeuter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 104f)
                arcToRelative(84f, 84f, 0f, true, false, -96f, 83.13f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(187.13f)
                arcTo(84.12f, 84.12f, 0f, false, false, 212f, 104f)
                close()
                moveToRelative(-84f, 60f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, -60f)
                arcTo(60.07f, 60.07f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _GenderNeuter!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNeuter: ImageVector? = null
