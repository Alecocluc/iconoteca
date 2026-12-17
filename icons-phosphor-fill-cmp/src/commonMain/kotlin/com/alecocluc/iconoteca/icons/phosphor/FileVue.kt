package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileVue: ImageVector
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
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(152f, 88f)
                verticalLineTo(44f)
                lineToRelative(44f, 44f)
                close()
                moveTo(87.54f, 154.69f)
                lineToRelative(-20f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -15.07f, 0f)
                lineToRelative(-20f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, -5.38f)
                lineTo(60f, 184.21f)
                lineToRelative(12.47f, -34.9f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, 5.38f)
                close()
                moveTo(184f, 160f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(184f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(-32f, -8f)
                verticalLineToRelative(38f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(38f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _FileVue!!
    }

@Suppress("ObjectPropertyName")
private var _FileVue: ImageVector? = null
