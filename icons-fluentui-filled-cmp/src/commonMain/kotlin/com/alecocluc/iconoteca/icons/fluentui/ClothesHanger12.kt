package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClothesHanger12: ImageVector
    get() {
        if (_ClothesHanger12 != null) {
            return _ClothesHanger12!!
        }
        _ClothesHanger12 = ImageVector.Builder(
            name = "ClothesHanger12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, -0.6f)
                arcToRelative(2f, 2f, 0f, true, true, 2.8f, 2.55f)
                lineToRelative(-0.16f, 0.1f)
                lineToRelative(3.33f, 1.93f)
                arcTo(1.73f, 1.73f, 0f, false, true, 9.27f, 10f)
                horizontalLineTo(2.73f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, -0.87f, -3.22f)
                lineTo(3.87f, 5.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.76f, 1.3f)
                lineTo(2.6f, 8.07f)
                arcToRelative(0.23f, 0.23f, 0f, false, false, 0.12f, 0.43f)
                horizontalLineToRelative(6.54f)
                arcToRelative(0.23f, 0.23f, 0f, false, false, 0.11f, -0.42f)
                lineToRelative(-3.44f, -2f)
                arcToRelative(1.38f, 1.38f, 0f, false, true, -0.32f, -2.15f)
                curveToRelative(0.19f, -0.22f, 0.42f, -0.38f, 0.62f, -0.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 2.5f)
                close()
            }
        }.build()
        return _ClothesHanger12!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger12: ImageVector? = null
