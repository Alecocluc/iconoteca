package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClothesHanger20: ImageVector
    get() {
        if (_ClothesHanger20 != null) {
            return _ClothesHanger20!!
        }
        _ClothesHanger20 = ImageVector.Builder(
            name = "ClothesHanger20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.94f, 0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.95f, -0.34f)
                arcToRelative(2f, 2f, 0f, true, true, 3.37f, 2.01f)
                lineToRelative(-0.27f, 0.3f)
                curveToRelative(-0.16f, 0.16f, -0.3f, 0.3f, -0.43f, 0.48f)
                curveToRelative(-0.2f, 0.25f, -0.28f, 0.45f, -0.28f, 0.63f)
                curveToRelative(0f, 0.28f, 0.15f, 0.53f, 0.4f, 0.66f)
                lineToRelative(6.17f, 3.3f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.82f, 3.29f)
                horizontalLineTo(3.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.82f, -3.3f)
                lineToRelative(5.33f, -2.84f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.48f, 0.88f)
                lineTo(3.4f, 12.6f)
                arcTo(0.75f, 0.75f, 0f, false, false, 3.75f, 14f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.35f, -1.41f)
                lineToRelative(-6.17f, -3.3f)
                curveToRelative(-0.57f, -0.3f, -0.93f, -0.9f, -0.93f, -1.54f)
                curveToRelative(0f, -0.5f, 0.24f, -0.92f, 0.49f, -1.24f)
                curveToRelative(0.16f, -0.22f, 0.37f, -0.44f, 0.55f, -0.62f)
                lineToRelative(0.2f, -0.22f)
                arcTo(1f, 1f, 0f, false, false, 10f, 4f)
                close()
            }
        }.build()
        return _ClothesHanger20!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger20: ImageVector? = null
