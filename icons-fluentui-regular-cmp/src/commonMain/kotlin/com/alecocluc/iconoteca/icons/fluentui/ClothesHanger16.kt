package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClothesHanger16: ImageVector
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
                moveTo(8f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.94f, 0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.95f, -0.34f)
                arcTo(2f, 2f, 0f, true, true, 9.34f, 5.5f)
                lineToRelative(-0.05f, 0.04f)
                curveToRelative(-0.22f, 0.2f, -0.41f, 0.37f, -0.57f, 0.56f)
                curveToRelative(-0.16f, 0.2f, -0.22f, 0.36f, -0.22f, 0.5f)
                curveToRelative(0f, 0.22f, 0.12f, 0.43f, 0.31f, 0.53f)
                lineTo(14.16f, 10f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.76f, 3f)
                horizontalLineTo(2.6f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.76f, -3f)
                lineToRelative(4.42f, -2.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.88f)
                lineTo(2.3f, 10.88f)
                arcTo(0.6f, 0.6f, 0f, false, false, 2.6f, 12f)
                horizontalLineToRelative(10.8f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.29f, -1.12f)
                lineTo(8.34f, 8f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.84f, -1.4f)
                curveToRelative(0f, -0.47f, 0.21f, -0.84f, 0.44f, -1.13f)
                curveToRelative(0.2f, -0.26f, 0.47f, -0.5f, 0.67f, -0.68f)
                lineToRelative(0.06f, -0.04f)
                arcTo(1f, 1f, 0f, false, false, 8f, 3f)
                close()
            }
        }.build()
        return _ClothesHanger16!!
    }

@Suppress("ObjectPropertyName")
private var _ClothesHanger16: ImageVector? = null
