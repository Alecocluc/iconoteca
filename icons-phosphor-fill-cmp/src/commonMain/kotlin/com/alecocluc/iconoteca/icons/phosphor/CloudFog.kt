package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CloudFog: ImageVector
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
                moveTo(168f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(56f)
                arcTo(8f, 8f, 0f, false, true, 168f, 224f)
                close()
                moveToRelative(-40f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, false, 128f, 192f)
                close()
                moveToRelative(56f, -8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(47.87f, -96.45f)
                arcToRelative(76f, 76f, 0f, false, false, -151.78f, 0.73f)
                arcTo(8.18f, 8.18f, 0f, false, true, 72f, 96f)
                lineToRelative(-0.6f, 0f)
                arcTo(8.14f, 8.14f, 0f, false, true, 64f, 87.39f)
                arcToRelative(92.48f, 92.48f, 0f, false, true, 2.33f, -16.51f)
                arcToRelative(4f, 4f, 0f, false, false, -5f, -4.78f)
                arcTo(52.09f, 52.09f, 0f, false, false, 24f, 116.36f)
                curveTo(24.2f, 145.07f, 48.12f, 168f, 76.84f, 168f)
                horizontalLineTo(156f)
                arcTo(76.08f, 76.08f, 0f, false, false, 231.87f, 87.55f)
                close()
            }
        }.build()
        return _CloudFog!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFog: ImageVector? = null
