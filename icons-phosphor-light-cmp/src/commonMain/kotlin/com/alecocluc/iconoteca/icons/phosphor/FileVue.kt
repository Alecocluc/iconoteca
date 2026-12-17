package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileVue: ImageVector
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
                moveTo(85.65f, 154f)
                lineToRelative(-20f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -11.3f, 0f)
                lineToRelative(-20f, -56f)
                arcToRelative(6f, 6f, 0f, true, true, 11.3f, -4f)
                lineTo(60f, 190.16f)
                lineTo(74.35f, 150f)
                arcToRelative(6f, 6f, 0f, false, true, 11.3f, 4f)
                close()
                moveTo(208f, 158f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(182f)
                verticalLineTo(186f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(182f)
                verticalLineTo(158f)
                close()
                moveToRelative(-64f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(38f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(38f)
                arcToRelative(24f, 24f, 0f, false, false, 48f, 0f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 144f, 146f)
                close()
                moveToRelative(70f, -58f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(94f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(38f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 56f, 26f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 4.25f, 1.76f)
                lineToRelative(56f, 56f)
                arcTo(6f, 6f, 0f, false, true, 214f, 88f)
                close()
                moveToRelative(-20.48f, -6f)
                lineTo(158f, 46.48f)
                verticalLineTo(82f)
                close()
            }
        }.build()
        return _FileVue!!
    }

@Suppress("ObjectPropertyName")
private var _FileVue: ImageVector? = null
