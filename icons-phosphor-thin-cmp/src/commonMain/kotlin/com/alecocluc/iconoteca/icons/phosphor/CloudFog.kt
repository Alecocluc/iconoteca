package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudFog: ImageVector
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
                moveTo(120f, 196f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(64f, -8f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-24f, 32f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(228f, 92f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, 72f)
                horizontalLineTo(76f)
                arcTo(48f, 48f, 0f, true, true, 87.51f, 69.39f)
                arcTo(72.08f, 72.08f, 0f, false, true, 228f, 92f)
                close()
                moveToRelative(-8f, 0f)
                arcTo(64.06f, 64.06f, 0f, false, false, 92f, 88.23f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, -0.46f)
                arcToRelative(71.63f, 71.63f, 0f, false, true, 1.42f, -10.65f)
                arcTo(40f, 40f, 0f, true, false, 76f, 156f)
                horizontalLineToRelative(80f)
                arcTo(64.07f, 64.07f, 0f, false, false, 220f, 92f)
                close()
            }
        }.build()
        return _CloudFog!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFog: ImageVector? = null
