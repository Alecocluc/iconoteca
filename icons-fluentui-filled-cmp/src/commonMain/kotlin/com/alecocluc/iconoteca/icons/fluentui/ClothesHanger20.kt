package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClothesHanger20: ImageVector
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
                moveTo(10f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0.57f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.36f, -0.64f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3.73f, 3.1f)
                curveToRelative(-0.23f, 0.16f, -0.43f, 0.32f, -0.56f, 0.49f)
                curveToRelative(-0.13f, 0.15f, -0.16f, 0.26f, -0.16f, 0.33f)
                curveToRelative(0f, 0.13f, 0.07f, 0.24f, 0.18f, 0.3f)
                lineToRelative(6.53f, 3.58f)
                arcToRelative(2f, 2f, 0f, false, true, -0.97f, 3.77f)
                horizontalLineTo(3.5f)
                arcToRelative(2f, 2f, 0f, false, true, -0.95f, -3.77f)
                lineToRelative(5.34f, -2.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.72f, 1.32f)
                lineToRelative(-5.35f, 2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, 0.94f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, -0.95f)
                lineTo(10.2f, 9.97f)
                curveToRelative(-0.6f, -0.32f, -0.96f, -0.95f, -0.96f, -1.62f)
                curveToRelative(0f, -0.54f, 0.24f, -0.97f, 0.5f, -1.29f)
                curveToRelative(0.26f, -0.31f, 0.58f, -0.56f, 0.84f, -0.75f)
                arcToRelative(1f, 1f, 0f, false, false, -0.6f, -1.81f)
                close()
            }
        }.build()
        return _ClothesHanger20!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger20: ImageVector? = null
