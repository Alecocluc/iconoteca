package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PhosphorLogo: ImageVector
    get() {
        if (_PhosphorLogo != null) {
            return _PhosphorLogo!!
        }
        _PhosphorLogo = ImageVector.Builder(
            name = "PhosphorLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 24f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(160f)
                arcToRelative(80.09f, 80.09f, 0f, false, false, 80f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcToRelative(72f, 72f, 0f, false, false, 0f, -144f)
                close()
                moveTo(128f, 223.5f)
                arcTo(64.14f, 64.14f, 0f, false, true, 72.51f, 168f)
                horizontalLineTo(128f)
                close()
                moveToRelative(0f, -94f)
                lineTo(77.68f, 40f)
                horizontalLineTo(128f)
                close()
                moveTo(144f, 152f)
                verticalLineTo(40f)
                arcToRelative(56f, 56f, 0f, false, true, 0f, 112f)
                close()
            }
        }.build()
        return _PhosphorLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PhosphorLogo: ImageVector? = null
