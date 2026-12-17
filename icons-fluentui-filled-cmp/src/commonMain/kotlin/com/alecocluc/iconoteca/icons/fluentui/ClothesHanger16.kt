package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClothesHanger16: ImageVector
    get() {
        if (_ClothesHanger16 != null) {
            return _ClothesHanger16!!
        }
        _ClothesHanger16 = ImageVector.Builder(
            name = "ClothesHanger16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.36f, -0.64f)
                arcTo(2.5f, 2.5f, 0f, true, true, 9.3f, 6.64f)
                curveToRelative(-0.19f, 0.12f, -0.34f, 0.23f, -0.44f, 0.35f)
                curveToRelative(-0.09f, 0.1f, -0.1f, 0.17f, -0.1f, 0.2f)
                curveToRelative(0f, 0.07f, 0.04f, 0.14f, 0.1f, 0.17f)
                lineToRelative(5.1f, 2.84f)
                arcToRelative(2.03f, 2.03f, 0f, false, true, -0.98f, 3.8f)
                horizontalLineTo(3.02f)
                arcToRelative(2.03f, 2.03f, 0f, false, true, -0.98f, -3.8f)
                lineToRelative(3.85f, -2.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.72f, 1.32f)
                lineToRelative(-3.84f, 2.14f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, 0.25f, 0.98f)
                horizontalLineToRelative(9.95f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, 0.26f, -0.99f)
                lineToRelative(-5.1f, -2.83f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, -0.88f, -1.49f)
                curveToRelative(0f, -0.49f, 0.22f, -0.88f, 0.46f, -1.17f)
                curveToRelative(0.24f, -0.29f, 0.54f, -0.5f, 0.8f, -0.66f)
                arcTo(1f, 1f, 0f, false, false, 8f, 3.5f)
                close()
            }
        }.build()
        return _ClothesHanger16!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger16: ImageVector? = null
