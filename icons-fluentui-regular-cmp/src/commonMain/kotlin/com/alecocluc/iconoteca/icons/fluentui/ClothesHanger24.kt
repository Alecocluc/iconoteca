package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClothesHanger24: ImageVector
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
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                arcTo(0.75f, 0.75f, 0f, true, true, 9.17f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, 4.59f, 3.43f)
                curveToRelative(-0.3f, 0.22f, -0.57f, 0.44f, -0.76f, 0.67f)
                curveToRelative(-0.18f, 0.22f, -0.25f, 0.4f, -0.25f, 0.56f)
                curveToRelative(0f, 0.24f, 0.13f, 0.46f, 0.35f, 0.58f)
                lineToRelative(7.6f, 4.11f)
                arcTo(2.47f, 2.47f, 0f, false, true, 19.53f, 19f)
                horizontalLineTo(4.47f)
                arcToRelative(2.47f, 2.47f, 0f, false, true, -1.17f, -4.65f)
                lineToRelative(6.1f, -3.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.71f, 1.32f)
                lineToRelative(-6.1f, 3.3f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, 0.46f, 1.83f)
                horizontalLineToRelative(15.06f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, 0.46f, -1.83f)
                lineToRelative(-7.6f, -4.11f)
                arcToRelative(2.16f, 2.16f, 0f, false, true, -1.14f, -1.9f)
                curveToRelative(0f, -0.62f, 0.28f, -1.13f, 0.6f, -1.52f)
                curveToRelative(0.3f, -0.38f, 0.7f, -0.69f, 1.03f, -0.92f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12f, 4.5f)
                close()
            }
        }.build()
        return _ClothesHanger24!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger24: ImageVector? = null
