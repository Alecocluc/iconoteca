package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileVue: ImageVector
    get() {
        if (_FileVue != null) {
            return _FileVue!!
        }
        _FileVue = ImageVector.Builder(
            name = "FileVue",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(83.77f, 153.35f)
                lineToRelative(-20f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -7.54f, 0f)
                lineToRelative(-20f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, 7.54f, -2.7f)
                lineTo(60f, 196.11f)
                lineToRelative(16.23f, -45.46f)
                arcToRelative(4f, 4f, 0f, false, true, 7.54f, 2.7f)
                close()
                moveTo(208f, 156f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(180f)
                verticalLineTo(184f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(180f)
                verticalLineTo(156f)
                close()
                moveToRelative(-64f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(38f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(38f)
                arcToRelative(22f, 22f, 0f, false, false, 44f, 0f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 144f, 148f)
                close()
                moveToRelative(68f, -60f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(36f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 56f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 2.83f, 1.17f)
                lineToRelative(56f, 56f)
                arcTo(4f, 4f, 0f, false, true, 212f, 88f)
                close()
                moveToRelative(-13.66f, -4f)
                lineTo(156f, 41.65f)
                verticalLineTo(84f)
                close()
            }
        }.build()
        return _FileVue!!
    }

@Suppress("ObjectPropertyName")
private var _FileVue: ImageVector? = null
