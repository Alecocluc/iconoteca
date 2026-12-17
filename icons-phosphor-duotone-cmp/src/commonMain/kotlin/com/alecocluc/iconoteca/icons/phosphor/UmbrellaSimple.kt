package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UmbrellaSimple: ImageVector
    get() {
        if (_UmbrellaSimple != null) {
            return _UmbrellaSimple!!
        }
        _UmbrellaSimple = ImageVector.Builder(
            name = "UmbrellaSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 136f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8.71f)
                arcToRelative(104.37f, 104.37f, 0f, false, true, 207.94f, 0f)
                arcTo(8f, 8f, 0f, false, true, 224f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 126.63f)
                arcTo(112.44f, 112.44f, 0f, false, false, 51.75f, 53.75f)
                arcToRelative(111.56f, 111.56f, 0f, false, false, -35.7f, 72.88f)
                arcTo(16f, 16f, 0f, false, false, 32f, 144f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(56f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -17.37f)
                close()
                moveTo(32f, 128f)
                lineToRelative(0f, 0f)
                arcTo(96.43f, 96.43f, 0f, false, true, 193.4f, 65.52f)
                arcTo(95.32f, 95.32f, 0f, false, true, 224f, 128f)
                close()
            }
        }.build()
        return _UmbrellaSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UmbrellaSimple: ImageVector? = null
