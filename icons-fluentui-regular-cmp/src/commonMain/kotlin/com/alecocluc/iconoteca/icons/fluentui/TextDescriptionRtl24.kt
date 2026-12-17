package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDescriptionRtl24: ImageVector
    get() {
        if (_TextDescriptionRtl24 != null) {
            return _TextDescriptionRtl24!!
        }
        _TextDescriptionRtl24 = ImageVector.Builder(
            name = "TextDescriptionRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 17f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(12.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineTo(8.75f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineTo(2.75f)
                horizontalLineToRelative(18.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineTo(2.75f)
                horizontalLineToRelative(18.5f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineTo(2.75f)
                horizontalLineToRelative(18.5f)
                close()
            }
        }.build()
        return _TextDescriptionRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDescriptionRtl24: ImageVector? = null
