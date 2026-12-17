package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.IdentificationBadge: ImageVector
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
                moveTo(151.11f, 166.13f)
                arcToRelative(38f, 38f, 0f, true, false, -46.22f, 0f)
                arcTo(65.75f, 65.75f, 0f, false, false, 75.2f, 188.4f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, 7.2f)
                arcToRelative(54f, 54f, 0f, false, true, 86.4f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, -7.2f)
                arcTo(65.75f, 65.75f, 0f, false, false, 151.11f, 166.13f)
                close()
                moveTo(128f, 110f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 110f)
                close()
                moveToRelative(72f, -84f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 200f, 26f)
                close()
                moveToRelative(2f, 190f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(90f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcTo(6f, 6f, 0f, false, true, 90f, 64f)
                close()
            }
        }.build()
        return _IdentificationBadge!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationBadge: ImageVector? = null
