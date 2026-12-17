package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NotionLogo: ImageVector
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
                moveTo(216f, 36f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(8f)
                verticalLineTo(161.28f)
                lineTo(118.51f, 42.22f)
                arcTo(12f, 12f, 0f, false, false, 108f, 36f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(8f)
                verticalLineTo(196f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(72f)
                verticalLineTo(94.72f)
                lineToRelative(65.49f, 119.06f)
                arcTo(12f, 12f, 0f, false, false, 148f, 220f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(60f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(80.3f, 60f)
                horizontalLineToRelative(20.6f)
                lineToRelative(74.8f, 136f)
                horizontalLineTo(155.1f)
                close()
            }
        }.build()
        return _NotionLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NotionLogo: ImageVector? = null
