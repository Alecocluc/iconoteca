package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cactus: ImageVector
    get() {
        if (_Cactus != null) {
            return _Cactus!!
        }
        _Cactus = ImageVector.Builder(
            name = "Cactus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(88f)
                verticalLineTo(144f)
                horizontalLineTo(84f)
                arcTo(68.07f, 68.07f, 0f, false, true, 16f, 76f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                arcTo(12f, 12f, 0f, false, false, 84f, 88f)
                horizontalLineToRelative(4f)
                verticalLineTo(56f)
                arcToRelative(40f, 40f, 0f, false, true, 80f, 0f)
                verticalLineToRelative(72f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, 68f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
            }
        }.build()
        return _Cactus!!
    }

@Suppress("ObjectPropertyName")
private var _Cactus: ImageVector? = null
