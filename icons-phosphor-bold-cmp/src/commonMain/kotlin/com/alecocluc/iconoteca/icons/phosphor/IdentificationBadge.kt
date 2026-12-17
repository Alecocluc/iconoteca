package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.IdentificationBadge: ImageVector
    get() {
        if (_IdentificationBadge != null) {
            return _IdentificationBadge!!
        }
        _IdentificationBadge = ImageVector.Builder(
            name = "IdentificationBadge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveToRelative(-4f, 192f)
                horizontalLineTo(60f)
                verticalLineTo(44f)
                horizontalLineTo(196f)
                close()
                moveTo(84f, 68f)
                arcTo(12f, 12f, 0f, false, true, 96f, 56f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 84f, 68f)
                close()
                moveToRelative(8.8f, 127.37f)
                arcToRelative(48f, 48f, 0f, false, true, 70.4f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 17.6f, -16.32f)
                arcToRelative(72f, 72f, 0f, false, false, -19.21f, -14.68f)
                arcToRelative(44f, 44f, 0f, true, false, -67.19f, 0f)
                arcToRelative(72.12f, 72.12f, 0f, false, false, -19.2f, 14.68f)
                arcToRelative(12f, 12f, 0f, false, false, 17.6f, 16.32f)
                close()
                moveTo(128f, 116f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 116f)
                close()
            }
        }.build()
        return _IdentificationBadge!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationBadge: ImageVector? = null
