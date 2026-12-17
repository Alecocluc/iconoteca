package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NotionLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 208f)
                horizontalLineTo(152f)
                lineTo(64f, 48f)
                horizontalLineToRelative(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(176.85f)
                lineTo(111f, 44.14f)
                arcTo(8f, 8f, 0f, false, false, 104f, 40f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineTo(200f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(72f)
                verticalLineTo(79.15f)
                lineToRelative(73f, 132.71f)
                arcToRelative(8f, 8f, 0f, false, false, 7f, 4.14f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(156.73f, 200f)
                lineTo(77.53f, 56f)
                horizontalLineTo(99.27f)
                lineToRelative(79.2f, 144f)
                close()
            }
        }.build()
        return _NotionLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NotionLogo: ImageVector? = null
