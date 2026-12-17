package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinkedinLogo: ImageVector
    get() {
        if (_LinkedinLogo != null) {
            return _LinkedinLogo!!
        }
        _LinkedinLogo = ImageVector.Builder(
            name = "LinkedinLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 26f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 40f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 216f, 26f)
                close()
                moveToRelative(2f, 190f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(94f, 112f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(88f, 28f)
                verticalLineToRelative(36f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(140f)
                arcToRelative(22f, 22f, 0f, false, false, -44f, 0f)
                verticalLineToRelative(36f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(2.11f)
                arcTo(34f, 34f, 0f, false, true, 182f, 140f)
                close()
                moveTo(98f, 84f)
                arcTo(10f, 10f, 0f, true, true, 88f, 74f)
                arcTo(10f, 10f, 0f, false, true, 98f, 84f)
                close()
            }
        }.build()
        return _LinkedinLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedinLogo: ImageVector? = null
