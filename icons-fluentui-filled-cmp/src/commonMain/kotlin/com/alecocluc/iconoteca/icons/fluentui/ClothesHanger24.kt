package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClothesHanger24: ImageVector
    get() {
        if (_ClothesHanger24 != null) {
            return _ClothesHanger24!!
        }
        _ClothesHanger24 = ImageVector.Builder(
            name = "ClothesHanger24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.38f, 0.9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.83f, -0.8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 4.7f, 4.57f)
                curveToRelative(-0.18f, 0.08f, -0.32f, 0.19f, -0.41f, 0.29f)
                curveToRelative(-0.08f, 0.1f, -0.08f, 0.14f, -0.08f, 0.14f)
                curveToRelative(0f, 0.04f, 0.02f, 0.07f, 0.05f, 0.1f)
                lineToRelative(7.55f, 4.18f)
                arcTo(2.73f, 2.73f, 0f, false, true, 19.27f, 19f)
                horizontalLineTo(4.74f)
                arcToRelative(2.74f, 2.74f, 0f, false, true, -1.37f, -5.12f)
                lineTo(9f, 10.63f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1.74f)
                lineTo(4.37f, 15.6f)
                arcTo(0.74f, 0.74f, 0f, false, false, 4.74f, 17f)
                horizontalLineToRelative(14.53f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 0.35f, -1.37f)
                lineToRelative(-7.54f, -4.2f)
                arcTo(2.1f, 2.1f, 0f, false, true, 11f, 9.6f)
                curveToRelative(0f, -1.2f, 0.98f, -1.93f, 1.64f, -2.24f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12f, 4.5f)
                close()
            }
        }.build()
        return _ClothesHanger24!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger24: ImageVector? = null
