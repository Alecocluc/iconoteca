package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudFog: ImageVector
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
                moveTo(120f, 200f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(64f, -24f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-24f, 36f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(232f, 88f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, 76f)
                horizontalLineTo(76f)
                arcTo(52f, 52f, 0f, true, true, 85f, 60.78f)
                arcTo(76f, 76f, 0f, false, true, 232f, 88f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(52f, 52f, 0f, false, false, -104f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                curveToRelative(0f, -1.24f, 0f, -2.48f, 0.09f, -3.71f)
                arcTo(29.28f, 29.28f, 0f, false, false, 76f, 84f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 56f)
                horizontalLineToRelative(80f)
                arcTo(52.06f, 52.06f, 0f, false, false, 208f, 88f)
                close()
            }
        }.build()
        return _CloudFog!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFog: ImageVector? = null
