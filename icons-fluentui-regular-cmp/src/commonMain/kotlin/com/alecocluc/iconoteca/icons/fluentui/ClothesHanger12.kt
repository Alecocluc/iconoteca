package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClothesHanger12: ImageVector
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
                moveTo(6f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.87f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.36f, 1.8f)
                lineToRelative(-0.12f, 0.13f)
                curveToRelative(-0.12f, 0.12f, -0.22f, 0.22f, -0.3f, 0.33f)
                curveToRelative(-0.12f, 0.13f, -0.14f, 0.22f, -0.14f, 0.28f)
                curveToRelative(0f, 0.1f, 0.06f, 0.2f, 0.15f, 0.25f)
                lineToRelative(3.69f, 2.05f)
                arcTo(1.29f, 1.29f, 0f, false, true, 9.7f, 10f)
                horizontalLineTo(2.3f)
                arcToRelative(1.29f, 1.29f, 0f, false, true, -0.63f, -2.41f)
                lineToRelative(2.6f, -1.45f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.48f, 0.88f)
                lineToRelative(-2.6f, 1.44f)
                arcTo(0.29f, 0.29f, 0f, false, false, 2.3f, 9f)
                horizontalLineTo(9.7f)
                arcToRelative(0.29f, 0.29f, 0f, false, false, 0.14f, -0.54f)
                lineTo(6.16f, 6.41f)
                curveToRelative(-0.4f, -0.23f, -0.66f, -0.66f, -0.66f, -1.12f)
                curveToRelative(0f, -0.38f, 0.17f, -0.68f, 0.34f, -0.9f)
                arcToRelative(4.79f, 4.79f, 0f, false, true, 0.51f, -0.54f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 3f)
                close()
            }
        }.build()
        return _ClothesHanger12!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger12: ImageVector? = null
