package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Disc: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -28.12f, -67.88f)
                lineToRelative(-45.25f, 45.25f)
                horizontalLineToRelative(0f)
                arcTo(32f, 32f, 0f, true, false, 160f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(39.2f, 96f)
                arcToRelative(39.77f, 39.77f, 0f, false, false, -5.84f, -14f)
                lineToRelative(34.23f, -34.24f)
                arcToRelative(87.54f, 87.54f, 0f, false, true, 20f, 48.28f)
                close()
                moveTo(152f, 128f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 128f)
                close()
                moveToRelative(-24f, 88f)
                arcTo(88f, 88f, 0f, true, true, 184.28f, 60.4f)
                lineTo(150f, 94.64f)
                arcTo(40f, 40f, 0f, true, false, 167.2f, 136f)
                horizontalLineToRelative(48.43f)
                arcTo(88.11f, 88.11f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _Disc!!
    }

@Suppress("ObjectPropertyName")
private var _Disc: ImageVector? = null
