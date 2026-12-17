package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NotionLogo: ImageVector
    get() {
        if (_NotionLogo != null) {
            return _NotionLogo!!
        }
        _NotionLogo = ImageVector.Builder(
            name = "NotionLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(200f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -7f, -4.14f)
                lineTo(72f, 79.15f)
                verticalLineTo(200f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 7f, 4.14f)
                lineToRelative(73f, 132.71f)
                verticalLineTo(56f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 224f, 48f)
                close()
            }
        }.build()
        return _NotionLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NotionLogo: ImageVector? = null
