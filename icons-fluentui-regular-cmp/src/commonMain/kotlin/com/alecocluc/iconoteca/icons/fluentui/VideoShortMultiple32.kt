package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShortMultiple32: ImageVector
    get() {
        if (_VideoShortMultiple32 != null) {
            return _VideoShortMultiple32!!
        }
        _VideoShortMultiple32 = ImageVector.Builder(
            name = "VideoShortMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 6.25f)
                curveToRelative(1.2f, 0.81f, 2f, 2.19f, 2f, 3.75f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.75f, -2f)
                horizontalLineTo(20f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(6.25f)
                close()
                moveTo(20f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineTo(22f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 22f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineTo(20f)
                close()
                moveTo(8.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 6.5f)
                verticalLineTo(22f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineTo(20f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20f, 4f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(2.5f, 7.75f)
                arcToRelative(2f, 2f, 0f, false, true, 3.06f, -1.7f)
                lineToRelative(4f, 2.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 3.4f)
                lineToRelative(-4f, 2.5f)
                arcToRelative(2f, 2f, 0f, false, true, -3.06f, -1.7f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _VideoShortMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShortMultiple32: ImageVector? = null
