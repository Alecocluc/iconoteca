package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Disc: ImageVector
    get() {
        if (_Disc != null) {
            return _Disc!!
        }
        _Disc = ImageVector.Builder(
            name = "Disc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(42.32f, 96f)
                arcToRelative(44f, 44f, 0f, false, false, -3.91f, -9.44f)
                lineToRelative(28.84f, -28.84f)
                arcTo(83.55f, 83.55f, 0f, false, true, 211.13f, 116f)
                close()
                moveTo(148f, 128f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 148f, 128f)
                close()
                moveToRelative(-20f, 84f)
                arcTo(84f, 84f, 0f, true, true, 178.28f, 60.75f)
                lineTo(149.43f, 89.59f)
                arcTo(44f, 44f, 0f, true, false, 170.32f, 140f)
                horizontalLineToRelative(40.81f)
                arcTo(84.12f, 84.12f, 0f, false, true, 128f, 212f)
                close()
            }
        }.build()
        return _Disc!!
    }

@Suppress("ObjectPropertyName")
private var _Disc: ImageVector? = null
