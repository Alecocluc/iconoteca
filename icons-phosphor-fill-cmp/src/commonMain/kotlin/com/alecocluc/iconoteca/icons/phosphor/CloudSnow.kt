package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CloudSnow: ImageVector
    get() {
        if (_CloudSnow != null) {
            return _CloudSnow!!
        }
        _CloudSnow = ImageVector.Builder(
            name = "CloudSnow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 196f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 88f, 196f)
                close()
                moveToRelative(28f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 116f, 200f)
                close()
                moveToRelative(48f, -16f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 184f)
                close()
                moveTo(68f, 224f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 68f, 224f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 156f, 224f)
                close()
                moveTo(231.87f, 87.55f)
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
        return _CloudSnow!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSnow: ImageVector? = null
