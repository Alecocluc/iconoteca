package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FilePpt: ImageVector
    get() {
        if (_FilePpt != null) {
            return _FilePpt!!
        }
        _FilePpt = ImageVector.Builder(
            name = "FilePpt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(202f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(158f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 222f, 152f)
                close()
                moveTo(90f, 172f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(54f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(64f)
                arcTo(26f, 26f, 0f, false, true, 90f, 172f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(54f)
                verticalLineToRelative(28f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 78f, 172f)
                close()
                moveToRelative(80f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(122f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(16f)
                arcTo(26f, 26f, 0f, false, true, 158f, 172f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(122f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(10f)
                arcTo(14f, 14f, 0f, false, false, 146f, 172f)
                close()
                moveTo(42f, 112f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 56f, 26f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 4.25f, 1.76f)
                lineToRelative(56f, 56f)
                arcTo(6f, 6f, 0f, false, true, 214f, 88f)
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
                close()
                moveTo(158f, 82f)
                horizontalLineToRelative(35.52f)
                lineTo(158f, 46.48f)
                close()
            }
        }.build()
        return _FilePpt!!
    }

@Suppress("ObjectPropertyName")
private var _FilePpt: ImageVector? = null
