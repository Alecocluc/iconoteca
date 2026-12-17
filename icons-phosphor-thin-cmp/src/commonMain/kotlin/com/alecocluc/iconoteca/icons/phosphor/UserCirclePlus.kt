package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserCirclePlus: ImageVector
    get() {
        if (_UserCirclePlus != null) {
            return _UserCirclePlus!!
        }
        _UserCirclePlus = ImageVector.Builder(
            name = "UserCirclePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(20f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(52f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(204f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(176f)
                arcTo(4f, 4f, 0f, false, true, 172f, 56f)
                close()
                moveToRelative(54.62f, 55.34f)
                arcToRelative(99.89f, 99.89f, 0f, true, true, -82f, -82f)
                arcToRelative(4f, 4f, 0f, false, true, -1.32f, 7.89f)
                arcTo(93.4f, 93.4f, 0f, false, false, 128f, 36f)
                arcTo(92f, 92f, 0f, false, false, 62.83f, 192.87f)
                arcToRelative(75.61f, 75.61f, 0f, false, true, 44.51f, -34f)
                arcToRelative(44f, 44f, 0f, true, true, 41.32f, 0f)
                arcToRelative(75.61f, 75.61f, 0f, false, true, 44.51f, 34f)
                arcTo(91.69f, 91.69f, 0f, false, false, 220f, 128f)
                arcToRelative(93.58f, 93.58f, 0f, false, false, -1.27f, -15.34f)
                arcToRelative(4f, 4f, 0f, false, true, 7.89f, -1.32f)
                close()
                moveTo(128f, 156f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 156f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(91.61f, 91.61f, 0f, false, false, 59.14f, -21.58f)
                arcToRelative(68f, 68f, 0f, false, false, -118.27f, 0f)
                arcTo(91.56f, 91.56f, 0f, false, false, 128f, 220f)
                close()
            }
        }.build()
        return _UserCirclePlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserCirclePlus: ImageVector? = null
