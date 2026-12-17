package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserCirclePlus: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(95.76f, 95.76f, 0f, false, true, -31.8f, 71.37f)
                arcTo(72f, 72f, 0f, false, false, 128f, 160f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcToRelative(72f, 72f, 0f, false, false, -64.2f, 39.37f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, true, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(16f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(208f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(64f)
                horizontalLineTo(176f)
                arcTo(8f, 8f, 0f, false, true, 168f, 56f)
                close()
                moveToRelative(62.56f, 54.68f)
                arcToRelative(103.92f, 103.92f, 0f, true, true, -85.24f, -85.24f)
                arcToRelative(8f, 8f, 0f, false, true, -2.64f, 15.78f)
                arcTo(88.07f, 88.07f, 0f, false, false, 40f, 128f)
                arcToRelative(87.62f, 87.62f, 0f, false, false, 22.24f, 58.41f)
                arcTo(79.66f, 79.66f, 0f, false, true, 98.3f, 157.66f)
                arcToRelative(48f, 48f, 0f, true, true, 59.4f, 0f)
                arcToRelative(79.66f, 79.66f, 0f, false, true, 36.06f, 28.75f)
                arcTo(87.62f, 87.62f, 0f, false, false, 216f, 128f)
                arcToRelative(88.85f, 88.85f, 0f, false, false, -1.22f, -14.68f)
                arcToRelative(8f, 8f, 0f, true, true, 15.78f, -2.64f)
                close()
                moveTo(128f, 152f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 152f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(87.57f, 87.57f, 0f, false, false, 53.92f, -18.5f)
                arcToRelative(64f, 64f, 0f, false, false, -107.84f, 0f)
                arcTo(87.57f, 87.57f, 0f, false, false, 128f, 216f)
                close()
            }
        }.build()
        return _UserCirclePlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserCirclePlus: ImageVector? = null
