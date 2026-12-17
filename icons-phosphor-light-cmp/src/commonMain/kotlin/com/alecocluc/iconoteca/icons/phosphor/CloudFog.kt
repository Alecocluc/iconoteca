package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CloudFog: ImageVector
    get() {
        if (_CloudFog != null) {
            return _CloudFog!!
        }
        _CloudFog = ImageVector.Builder(
            name = "CloudFog",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 198f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(64f, -12f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-24f, 32f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(230f, 92f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, 74f)
                horizontalLineTo(76f)
                arcTo(50f, 50f, 0f, true, true, 86.2f, 67f)
                arcTo(74.08f, 74.08f, 0f, false, true, 230f, 92f)
                close()
                moveToRelative(-12f, 0f)
                arcTo(62.06f, 62.06f, 0f, false, false, 94f, 88.35f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, -0.7f)
                arcToRelative(75.84f, 75.84f, 0f, false, true, 1.07f, -9f)
                arcTo(38f, 38f, 0f, true, false, 76f, 154f)
                horizontalLineToRelative(80f)
                arcTo(62.07f, 62.07f, 0f, false, false, 218f, 92f)
                close()
            }
        }.build()
        return _CloudFog!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFog: ImageVector? = null
